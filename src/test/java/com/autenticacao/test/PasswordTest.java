package com.autenticacao.test;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTest {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        String senhaTexto = "admin123";
        String hashEsperado = "$2a$10$N.zmdr9k7uOCQb376NoUnuTrukrnKrERdQk8AiXKMQ6btf8K0pjt6";
        
        System.out.println("=== TESTE DE SENHA ===");
        System.out.println("Senha texto: " + senhaTexto);
        System.out.println("Hash esperado: " + hashEsperado);
        
        // Gerar novo hash
        String novoHash = encoder.encode(senhaTexto);
        System.out.println("Novo hash: " + novoHash);
        
        // Testar validacao
        boolean validaEsperado = encoder.matches(senhaTexto, hashEsperado);
        boolean validaNovo = encoder.matches(senhaTexto, novoHash);
        
        System.out.println("Valida hash esperado: " + validaEsperado);
        System.out.println("Valida novo hash: " + validaNovo);
    }
}