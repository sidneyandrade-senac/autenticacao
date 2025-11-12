package com.autenticacao.service;

import com.autenticacao.dto.ClienteRequestDTO;
import com.autenticacao.dto.ClienteResponseDTO;
import com.autenticacao.entity.Cliente;
import com.autenticacao.exception.BusinessException;
import com.autenticacao.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {
    
    @Mock
    private ClienteRepository clienteRepository;
    
    @InjectMocks
    private ClienteService clienteService;
    
    private ClienteRequestDTO clienteRequestDTO;
    private Cliente cliente;
    
    @BeforeEach
    void setUp() {
        clienteRequestDTO = new ClienteRequestDTO();
        clienteRequestDTO.setNome("João Silva");
        clienteRequestDTO.setEmail("joao@email.com");
        clienteRequestDTO.setCpf("12345678901");
        clienteRequestDTO.setTelefone("11987654321");
        clienteRequestDTO.setEndereco("Rua das Flores, 123");
        
        cliente = new Cliente();
        cliente.setId(1L);
        cliente.setNome("João Silva");
        cliente.setEmail("joao@email.com");
        cliente.setCpf("12345678901");
        cliente.setTelefone("11987654321");
        cliente.setEndereco("Rua das Flores, 123");
        cliente.setStatus(true);
        cliente.setDataCadastro(LocalDateTime.now());
    }
    
    @Test
    void testSalvarCliente_Sucesso() {
        // Arrange
        when(clienteRepository.existsByEmail(anyString())).thenReturn(false);
        when(clienteRepository.existsByCpf(anyString())).thenReturn(false);
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);
        
        // Act
        ClienteResponseDTO result = clienteService.salvarCliente(clienteRequestDTO);
        
        // Assert
        assertNotNull(result);
        assertEquals("João Silva", result.getNome());
        assertEquals("joao@email.com", result.getEmail());
        verify(clienteRepository).save(any(Cliente.class));
    }
    
    @Test
    void testSalvarCliente_EmailJaExiste() {
        // Arrange
        when(clienteRepository.existsByEmail(anyString())).thenReturn(true);
        
        // Act & Assert
        BusinessException exception = assertThrows(BusinessException.class, 
            () -> clienteService.salvarCliente(clienteRequestDTO));
        
        assertEquals("Email ja esta em uso por outro cliente", exception.getMessage());
        verify(clienteRepository, never()).save(any(Cliente.class));
    }
    
    @Test
    void testBuscarPorId_Sucesso() {
        // Arrange
        when(clienteRepository.findByIdAndStatusTrue(1L)).thenReturn(Optional.of(cliente));
        
        // Act
        ClienteResponseDTO result = clienteService.buscarPorId(1L);
        
        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("João Silva", result.getNome());
    }
    
    @Test
    void testBuscarPorId_ClienteNaoEncontrado() {
        // Arrange
        when(clienteRepository.findByIdAndStatusTrue(1L)).thenReturn(Optional.empty());
        
        // Act & Assert
        BusinessException exception = assertThrows(BusinessException.class, 
            () -> clienteService.buscarPorId(1L));
        
        assertEquals("Cliente nao encontrado ou inativo", exception.getMessage());
    }
    
    @Test
    void testListarClientes_Sucesso() {
        // Arrange
        Pageable pageable = PageRequest.of(0, 10);
        Page<Cliente> clientePage = new PageImpl<>(List.of(cliente));
        when(clienteRepository.findByStatusTrue(pageable)).thenReturn(clientePage);
        
        // Act
        Page<ClienteResponseDTO> result = clienteService.listarClientes(pageable);
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        assertEquals("João Silva", result.getContent().get(0).getNome());
    }
    
    @Test
    void testDesativarCliente_Sucesso() {
        // Arrange
        when(clienteRepository.findByIdAndStatusTrue(1L)).thenReturn(Optional.of(cliente));
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);
        
        // Act
        assertDoesNotThrow(() -> clienteService.desativarCliente(1L));
        
        // Assert
        verify(clienteRepository).save(any(Cliente.class));
    }
}