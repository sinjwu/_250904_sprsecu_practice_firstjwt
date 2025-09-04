package com.example._250904_sprsecu_practice_firstjwt.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JwtGenerateRequest {
    @JsonProperty("subject")
    private String subject;
    @JsonProperty("username")
    private String username;
    @JsonProperty("email")
    private String email;
    @JsonProperty("roles")
    private String[] roles;
    public JwtGenerateRequest() {}
    public JwtGenerateRequest(String subject, String username, String email, String[] roles) {
        this.subject = subject;
        this.username = username;
        this.email = email;
        this.roles = roles;
    }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String[] getRoles() { return roles; }
    public void setRoles(String[] roles) { this.roles = roles; }
}
