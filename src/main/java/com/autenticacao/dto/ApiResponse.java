package com.autenticacao.dto;

import java.time.LocalDateTime;

public class ApiResponse<T> {
    
    private int status;
    private String mensagem;
    private T dados;
    private LocalDateTime timestamp;
    
    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }
    
    public ApiResponse(int status, String mensagem, T dados) {
        this();
        this.status = status;
        this.mensagem = mensagem;
        this.dados = dados;
    }
    
    public static <T> ApiResponse<T> sucesso(String mensagem, T dados) {
        return new ApiResponse<>(200, mensagem, dados);
    }
    
    public static <T> ApiResponse<T> erro(int status, String mensagem) {
        return new ApiResponse<>(status, mensagem, null);
    }
    
    // Getters e Setters
    public int getStatus() {
        return status;
    }
    
    public void setStatus(int status) {
        this.status = status;
    }
    
    public String getMensagem() {
        return mensagem;
    }
    
    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
    
    public T getDados() {
        return dados;
    }
    
    public void setDados(T dados) {
        this.dados = dados;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}