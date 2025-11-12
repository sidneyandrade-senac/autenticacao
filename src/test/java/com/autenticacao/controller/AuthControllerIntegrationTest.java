package com.autenticacao.controller;

import com.autenticacao.dto.LoginRequestDTO;
import com.autenticacao.entity.Usuario;
import com.autenticacao.enums.Role;
import com.autenticacao.repository.UsuarioRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureWebMvc
@ActiveProfiles("test")
@Transactional
class AuthControllerIntegrationTest {
    
    @Autowired
    private WebApplicationContext context;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    private MockMvc mockMvc;
    
    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .apply(springSecurity())
                .build();
        
        // Criar usuário de teste
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword(passwordEncoder.encode("admin123"));
        usuario.setRole(Role.ADMIN);
        usuarioRepository.save(usuario);
    }
    
    @Test
    void testLogin_Sucesso() throws Exception {
        // Arrange
        LoginRequestDTO loginRequest = new LoginRequestDTO("admin", "admin123");
        
        // Act & Assert
        mockMvc.perform(post("/api/v1/public/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.mensagem").value("Login realizado com sucesso"))
                .andExpect(jsonPath("$.dados.token").exists())
                .andExpect(jsonPath("$.dados.username").value("admin"))
                .andExpect(jsonPath("$.dados.role").value("ADMIN"));
    }
    
    @Test
    void testLogin_CredenciaisInvalidas() throws Exception {
        // Arrange
        LoginRequestDTO loginRequest = new LoginRequestDTO("admin", "senhaErrada");
        
        // Act & Assert
        mockMvc.perform(post("/api/v1/public/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.mensagem").value("Credenciais invalidas"));
    }
    
    @Test
    void testLogin_DadosInvalidos() throws Exception {
        // Arrange
        LoginRequestDTO loginRequest = new LoginRequestDTO("", "");
        
        // Act & Assert
        mockMvc.perform(post("/api/v1/public/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem").value("Dados invalidos"));
    }
}