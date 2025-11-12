package com.autenticacao.util;

import com.autenticacao.entity.Usuario;
import com.autenticacao.enums.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {
    
    private JwtUtil jwtUtil;
    private Usuario usuario;
    
    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();
        ReflectionTestUtils.setField(jwtUtil, "jwtSecret", "SENACSecretKeyForJWTToken123456789012345678901234567890");
        ReflectionTestUtils.setField(jwtUtil, "jwtExpirationMs", 86400000);
        
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("admin");
        usuario.setPassword("password");
        usuario.setRole(Role.ADMIN);
    }
    
    @Test
    void testGerarToken_Sucesso() {
        // Act
        String token = jwtUtil.generateToken(usuario);
        
        // Assert
        assertNotNull(token);
        assertFalse(token.isEmpty());
    }
    
    @Test
    void testExtrairUsername_Sucesso() {
        // Arrange
        String token = jwtUtil.generateToken(usuario);
        
        // Act
        String username = jwtUtil.extractUsername(token);
        
        // Assert
        assertEquals("admin", username);
    }
    
    @Test
    void testValidarToken_TokenValido() {
        // Arrange
        String token = jwtUtil.generateToken(usuario);
        
        // Act
        Boolean isValid = jwtUtil.validateToken(token, usuario);
        
        // Assert
        assertTrue(isValid);
    }
    
    @Test
    void testValidarToken_UsuarioIncorreto() {
        // Arrange
        String token = jwtUtil.generateToken(usuario);
        Usuario outroUsuario = new Usuario();
        outroUsuario.setUsername("outro");
        
        // Act
        Boolean isValid = jwtUtil.validateToken(token, outroUsuario);
        
        // Assert
        assertFalse(isValid);
    }
}