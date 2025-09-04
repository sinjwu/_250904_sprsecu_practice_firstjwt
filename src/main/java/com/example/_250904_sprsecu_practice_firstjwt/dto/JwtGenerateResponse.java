package com.example._250904_sprsecu_practice_firstjwt.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JwtGenerateResponse {
    @JsonProperty("token")
    private String token;
    @JsonProperty("tokenType")
    private String tokenType = "Bearer";
    @JsonProperty("expiresIn")
    private long expiresIn;
    public JwtGenerateResponse() {}
    public JwtGenerateResponse(String token, long expiresIn) {
        this.token = token;
        this.expiresIn = expiresIn;
    }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getTokenType() { return tokenType; }
    public void setTokenType(String tokenType) { this.tokenType = tokenType; }
    public long getExpiresIn() { return expiresIn; }
    public void setExpiresIn(long expiresIn) { this.expiresIn = expiresIn; }
}
