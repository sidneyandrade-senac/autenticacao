package com.autenticacao.config;

import com.autenticacao.entity.Usuario;
import com.autenticacao.enums.Role;
import com.autenticacao.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Verificar se ja existem usuarios no banco
        if (usuarioRepository.count() == 0) {
            System.out.println("=== Criando usuarios padrao ===");
            
            String senhaTexto = "admin123";
            String senhaHash = passwordEncoder.encode(senhaTexto);
            
            // Criar usuario admin
            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword(senhaHash);
            admin.setRole(Role.ADMIN);
            usuarioRepository.save(admin);
            
            // Criar usuario comum
            Usuario usuario = new Usuario();
            usuario.setUsername("usuario");
            usuario.setPassword(senhaHash);
            usuario.setRole(Role.USER);
            usuarioRepository.save(usuario);
            
            System.out.println("=== Usuarios criados com sucesso ===");
            System.out.println("Admin: admin/admin123");
            System.out.println("User: usuario/admin123");
        } else {
            System.out.println("=== Usuarios ja existem no banco ===");
        }
    }
}