package com.example._250904_sprsecu_practice_firstjwt.service;

import com.example._250904_sprsecu_practice_firstjwt.config.JwtConfig;
import com.example._250904_sprsecu_practice_firstjwt.dto.JwtAnalysisResponse;
import com.example._250904_sprsecu_practice_firstjwt.dto.JwtGenerateRequest;
import com.example._250904_sprsecu_practice_firstjwt.dto.JwtGenerateResponse;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {
    private final JwtConfig jwtConfig;
    private final SecretKey secretKey;
    private final ObjectMapper objectMapper;
    public JwtService(JwtConfig jwtconfig) {
        this.jwtConfig = jwtconfig;
        this.secretKey = Keys.hmacShaKeyFor(jwtConfig.getSecret().getBytes(StandardCharsets.UTF_8));
        this.objectMapper = new ObjectMapper();
    }
    public JwtGenerateResponse generateToken(JwtGenerateRequest request) {
        Date now = new Date();
        Date expirationDate = new Date(now.getTime() + jwtConfig.getExpiration() * 1000);
        JwtBuilder builder = Jwts.builder()
                .subject(request.getSubject())
                .issuedAt(now)
                .expiration(expirationDate)
                .signWith(secretKey, Jwts.SIG.HS256);
        if (request.getUsername() != null) {
            builder.claim("username", request.getUsername());
        }
        if (request.getEmail() != null) {
            builder.claim("email", request.getEmail());
        }
        if (request.getRoles() != null) {
            builder.claim("roles", Arrays.asList(request.getRoles()));
        }
        String token = builder.compact();
        return new JwtGenerateResponse(token, jwtConfig.getExpiration());
    }
    public JwtAnalysisResponse analysisToken(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 3) {
                return JwtAnalysisResponse.failure("올바른 JWT 형식이 아닙니다. 3개의 부분이 필요합니다.");
            }
            String headerPart = parts[0];
            String payloadPart = parts[1];
            String signaturePart = parts[2];
            Map<String, Object> header = decodeJwtPart(headerPart);
            Map<String, Object> payload = decodeJwtPart(payloadPart);
            boolean isValid = validateToken(token);
            if(!isValid) {
                return JwtAnalysisResponse.failure("토큰 서명이 유효하지 않습니다.");
            }
            return JwtAnalysisResponse.success(
                    header,
                    payload,
                    signaturePart,
                    headerPart,
                    payloadPart,
                    signaturePart
            );
        } catch (Exception e) {
            return JwtAnalysisResponse.failure("토큰 분석 중 오류가 발생했습니다: " + e.getMessage());
        }
    }
    private Map<String, Object> decodeJwtPart(String encodedPart) throws Exception {
        byte[] decodedBytes = Base64.decodeBase64(encodedPart);
        String decodedJson = new String(decodedBytes, StandardCharsets.UTF_8);
        return objectMapper.readValue(decodedJson, new TypeReference<>() {});
    }
    public boolean validateToken(String token) {
        try {
            Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
    public Claims getClaimsFromToken(String token) {
        return Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload();
    }
    public Map<String, Object> manualTokenAnalysis(String token) {
        Map<String, Object> analysis = new HashMap<>();
        try {
            String[] parts = token.split("\\.");
            String headerJson = new String(Base64.decodeBase64(parts[0]), StandardCharsets.UTF_8);
            analysis.put("header_json", headerJson);
            analysis.put("header_base64", parts[0]);
            String payloadJson = new String(Base64.decodeBase64(parts[1]), StandardCharsets.UTF_8);
            analysis.put("payload_json", payloadJson);
            analysis.put("payload_base64", parts[1]);
            analysis.put("signature_base64", parts[2]);
            String signingInput = parts[0] + "." + parts[1];
            analysis.put("signing_input", signingInput);
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKey);
            byte[] signatureBytes = mac.doFinal(signingInput.getBytes(StandardCharsets.UTF_8));
            String calculatedSignature = Base64.encodeBase64URLSafeString(signatureBytes);
            analysis.put("calculated_signature", calculatedSignature);
            analysis.put("signature_match", calculatedSignature.equals(parts[2]));
        } catch (Exception e) {
            analysis.put("error", e.getMessage());
        }
        return analysis;
    }
}
