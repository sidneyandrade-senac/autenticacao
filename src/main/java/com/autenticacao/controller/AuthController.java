package com.autenticacao.controller;

import com.autenticacao.dto.ApiResponse;
import com.autenticacao.dto.LoginRequestDTO;
import com.autenticacao.dto.LoginResponseDTO;
import com.autenticacao.entity.Usuario;
import com.autenticacao.util.JwtUtil;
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
    public ResponseEntity<ApiResponse<LoginResponseDTO>> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );
        
        Usuario usuario = (Usuario) authentication.getPrincipal();
        String token = jwtUtil.generateToken(usuario);
        
        LoginResponseDTO loginResponse = new LoginResponseDTO(token, usuario.getUsername(), usuario.getRole());
        ApiResponse<LoginResponseDTO> response = ApiResponse.sucesso("Login realizado com sucesso", loginResponse);
        
        return ResponseEntity.ok(response);
    }
}