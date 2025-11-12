package com.autenticacao.dto;

import com.autenticacao.enums.Role;

public class LoginResponseDTO {
    
    private String token;
    private String type = "Bearer";
    private String username;
    private Role role;
    
    // Construtores
    public LoginResponseDTO() {}
    
    public LoginResponseDTO(String token, String username, Role role) {
        this.token = token;
        this.username = username;
        this.role = role;
    }
    
    // Getters e Setters
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public Role getRole() {
        return role;
    }
    
    public void setRole(Role role) {
        this.role = role;
    }
}