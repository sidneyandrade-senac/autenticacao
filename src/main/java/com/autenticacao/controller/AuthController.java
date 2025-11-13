package com.autenticacao.controller;

import com.autenticacao.dto.ApiResponse;
import com.autenticacao.dto.LoginRequestDTO;
import com.autenticacao.dto.LoginResponseDTO;
import com.autenticacao.entity.Usuario;
import com.autenticacao.util.JwtUtil;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/public/auth")
public class AuthController {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDTO>> login(
            @Valid @RequestBody LoginRequestDTO loginRequest,
            HttpServletResponse httpResponse) {
        
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );
        
        Usuario usuario = (Usuario) authentication.getPrincipal();
        String token = jwtUtil.generateToken(usuario);
        
        // Criar cookie httpOnly com o token
        Cookie cookie = new Cookie("token", token);
        cookie.setHttpOnly(true);  // JavaScript nao pode acessar (protecao XSS)
        cookie.setSecure(false);   // true apenas em HTTPS (false para desenvolvimento)
        cookie.setPath("/");       // Disponivel em toda aplicacao
        cookie.setMaxAge(24 * 60 * 60); // 24 horas em segundos
        httpResponse.addCookie(cookie);
        
        // Retornar informacoes do usuario (sem o token)
        LoginResponseDTO loginResponse = new LoginResponseDTO(null, usuario.getUsername(), usuario.getRole());
        ApiResponse<LoginResponseDTO> response = ApiResponse.sucesso(
            "Login realizado com sucesso. Token armazenado em cookie httpOnly.", 
            loginResponse
        );
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(HttpServletResponse httpResponse) {
        // Remover cookie
        Cookie cookie = new Cookie("token", null);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(0); // Expira imediatamente
        httpResponse.addCookie(cookie);
        
        ApiResponse<Void> response = ApiResponse.sucesso("Logout realizado com sucesso", null);
        return ResponseEntity.ok(response);
    }
}