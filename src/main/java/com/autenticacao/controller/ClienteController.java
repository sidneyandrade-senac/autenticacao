package com.autenticacao.controller;

import com.autenticacao.dto.ApiResponse;
import com.autenticacao.dto.ClienteRequestDTO;
import com.autenticacao.dto.ClienteResponseDTO;
import com.autenticacao.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {
    
    @Autowired
    private ClienteService clienteService;
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ClienteResponseDTO>> criarCliente(@Valid @RequestBody ClienteRequestDTO clienteRequest) {
        ClienteResponseDTO cliente = clienteService.salvarCliente(clienteRequest);
        ApiResponse<ClienteResponseDTO> response = ApiResponse.sucesso("Cliente criado com sucesso", cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public ResponseEntity<ApiResponse<ClienteResponseDTO>> buscarCliente(@PathVariable Long id) {
        ClienteResponseDTO cliente = clienteService.buscarPorId(id);
        ApiResponse<ClienteResponseDTO> response = ApiResponse.sucesso("Cliente encontrado", cliente);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public ResponseEntity<ApiResponse<Page<ClienteResponseDTO>>> listarClientes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") 
            ? Sort.by(sortBy).descending() 
            : Sort.by(sortBy).ascending();
            
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<ClienteResponseDTO> clientes = clienteService.listarClientes(pageable);
        
        ApiResponse<Page<ClienteResponseDTO>> response = ApiResponse.sucesso("Clientes listados com sucesso", clientes);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ClienteResponseDTO>> editarCliente(
            @PathVariable Long id, 
            @Valid @RequestBody ClienteRequestDTO clienteRequest) {
        
        ClienteResponseDTO cliente = clienteService.editarCliente(id, clienteRequest);
        ApiResponse<ClienteResponseDTO> response = ApiResponse.sucesso("Cliente atualizado com sucesso", cliente);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Object>> desativarCliente(@PathVariable Long id) {
        clienteService.desativarCliente(id);
        ApiResponse<Object> response = ApiResponse.sucesso("Cliente desativado com sucesso", null);
        return ResponseEntity.ok(response);
    }
}