package com.example._250904_sprsecu_practice_firstjwt.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public class JwtAnalysisResponse {
    @JsonProperty("valid")
    private boolean valid;
    @JsonProperty("header")
    private Map<String, Object> header;
    @JsonProperty("payload")
    private Map<String, Object> payload;
    @JsonProperty("signature")
    private String signature;
    @JsonProperty("headerRaw")
    private String headerRaw;
    @JsonProperty("payloadRaw")
    private String payloadRaw;
    @JsonProperty("signatureRaw")
    private String signatureRaw;
    @JsonProperty("errorMessage")
    private String errorMessage;
    public JwtAnalysisResponse() {}
    public static JwtAnalysisResponse success(
            Map<String, Object> header,
            Map<String, Object> payload,
            String signature,
            String headerRaw,
            String payloadRaw,
            String signatureRaw
            ) {
        JwtAnalysisResponse response = new JwtAnalysisResponse();
        response.valid = true;
        response.header = header;
        response.payload = payload;
        response.signature = signature;
        response.headerRaw = headerRaw;
        response.payloadRaw = payloadRaw;
        response.signatureRaw = signatureRaw;
        return response;
    }
    public static JwtAnalysisResponse failure(String errorMessage) {
        JwtAnalysisResponse response = new JwtAnalysisResponse();
        response.valid = false;
        response.errorMessage = errorMessage;
        return response;
    }
    public boolean isValid() { return valid; }
    public void setValid(boolean valid) { this.valid = valid; }
    public Map<String, Object> getHeader() { return header; }
    public void setHeader(Map<String, Object> header) { this.header = header; }
    public Map<String, Object> getPayload() { return payload; }
    public void setPayload(Map<String, Object> payload) { this.payload = payload; }
    public String getSignature() { return signature; }
    public void setSignature(String signature) { this.signature = signature; }
    public String getHeaderRaw() { return headerRaw; }
    public void setHeaderRaw(String headerRaw) { this.headerRaw = headerRaw; }
    public String getPayloadRaw() { return payloadRaw; }
    public void setPayloadRaw(String payloadRaw) { this.payloadRaw = payloadRaw; }
    public String getSignatureRaw() { return signatureRaw; }
    public void setSignatureRaw(String signatureRaw) { this.signatureRaw = signatureRaw; }
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
}
