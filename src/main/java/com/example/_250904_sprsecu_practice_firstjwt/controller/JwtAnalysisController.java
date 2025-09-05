package com.example._250904_sprsecu_practice_firstjwt.controller;

import com.example._250904_sprsecu_practice_firstjwt.dto.JwtAnalysisResponse;
import com.example._250904_sprsecu_practice_firstjwt.dto.JwtGenerateRequest;
import com.example._250904_sprsecu_practice_firstjwt.dto.JwtGenerateResponse;
import com.example._250904_sprsecu_practice_firstjwt.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/jwt")
public class JwtAnalysisController {
    private final JwtService jwtService;
    @Autowired
    public JwtAnalysisController(JwtService jwtService) {
        this.jwtService = jwtService;
    }
    @PostMapping("/generate")
    public ResponseEntity<JwtGenerateResponse> generateToken(@RequestBody JwtGenerateRequest request) {
        JwtGenerateResponse response = jwtService.generateToken(request);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/analyze")
    public ResponseEntity<JwtAnalysisResponse> analyzeToken(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        if(token == null || token.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(JwtAnalysisResponse.failure("토큰이 제공되지 않았습니다."));
        }
        JwtAnalysisResponse response = jwtService.analysisToken(token);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/validate")
    public ResponseEntity<Map<String, Object>> validateToken(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        boolean isValid = jwtService.validateToken(token);
        Map<String, Object> response = Map.of(
                "valid", isValid,
                "message", isValid ? "토큰이 유효합니다." : "토큰이 유효하지 않습니다."
        );
        return ResponseEntity.ok(response);
    }
    @PostMapping("/manual-analyze")
    public ResponseEntity<Map<String, Object>> manualAnalyze(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        Map<String, Object> analysis = jwtService.manualTokenAnalysis(token);
        return ResponseEntity.ok(analysis);
    }
    @GetMapping("/sample")
    public ResponseEntity<JwtGenerateResponse> generateSampleToken() {
        JwtGenerateRequest request = new JwtGenerateRequest(
                "user123",
                "john.doe",
                "john@example.com",
                new String[]{"USER", "ADMIN"}
        );
        JwtGenerateResponse response = jwtService.generateToken(request);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/structure-info")
    public ResponseEntity<Map<String, Object>> getJwtStructureInfo() {
        Map<String, Object> info = Map.of(
                "format", "Header.Payload.Signature",
                "header", Map.of(
                        "description", "토큰 메타데이터",
                        "contains", new String[]{"alg", "typ"}
                ),
                "payload", Map.of(
                        "description", "실제 사용자 데이터",
                        "standard_claims", new String[]{"sub", "iat", "exp", "iss", "aud"},
                        "custom_claims", "사용자 정의 데이터"
                ),
                "signature", Map.of(
                        "description", "변조 방지 서명",
                        "algorithm", "HMAC-SHA256",
                        "formula", "HMACSHA256(base64UrlEncode(header) + '.' + base64UrlEncode(payload), secret)"
                )
        );
        return ResponseEntity.ok(info);
    }
}
