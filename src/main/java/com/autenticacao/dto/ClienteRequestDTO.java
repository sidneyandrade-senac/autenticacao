package com.autenticacao.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CPF;

public class ClienteRequestDTO {
    
    @NotBlank(message = "Nome e obrigatorio")
    private String nome;
    
    @Email(message = "Email deve ser valido")
    @NotBlank(message = "Email e obrigatorio")
    private String email;
    
    private String telefone;
    
    @CPF(message = "CPF deve ser valido")
    @NotBlank(message = "CPF e obrigatorio")
    private String cpf;
    
    private String endereco;
    
    // Construtores
    public ClienteRequestDTO() {}
    
    public ClienteRequestDTO(String nome, String email, String telefone, String cpf, String endereco) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cpf = cpf;
        this.endereco = endereco;
    }
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTelefone() {
        return telefone;
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    public String getEndereco() {
        return endereco;
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}