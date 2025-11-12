package com.autenticacao.service;

import com.autenticacao.dto.ClienteRequestDTO;
import com.autenticacao.dto.ClienteResponseDTO;
import com.autenticacao.entity.Cliente;
import com.autenticacao.exception.BusinessException;
import com.autenticacao.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    @Transactional
    public ClienteResponseDTO salvarCliente(ClienteRequestDTO requestDTO) {
        validarEmailUnico(requestDTO.getEmail(), null);
        validarCpfUnico(requestDTO.getCpf(), null);
        
        Cliente cliente = new Cliente(
            requestDTO.getNome(),
            requestDTO.getEmail(),
            requestDTO.getTelefone(),
            requestDTO.getCpf(),
            requestDTO.getEndereco()
        );
        
        Cliente clienteSalvo = clienteRepository.save(cliente);
        return mapearParaResponseDTO(clienteSalvo);
    }
    
    @Transactional(readOnly = true)
    public ClienteResponseDTO buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findByIdAndStatusTrue(id)
                .orElseThrow(() -> new BusinessException("Cliente nao encontrado ou inativo"));
        
        return mapearParaResponseDTO(cliente);
    }
    
    @Transactional(readOnly = true)
    public Page<ClienteResponseDTO> listarClientes(Pageable pageable) {
        Page<Cliente> clientes = clienteRepository.findByStatusTrue(pageable);
        return clientes.map(this::mapearParaResponseDTO);
    }
    
    @Transactional
    public ClienteResponseDTO editarCliente(Long id, ClienteRequestDTO requestDTO) {
        Cliente cliente = clienteRepository.findByIdAndStatusTrue(id)
                .orElseThrow(() -> new BusinessException("Cliente nao encontrado ou inativo"));
        
        validarEmailUnico(requestDTO.getEmail(), id);
        validarCpfUnico(requestDTO.getCpf(), id);
        
        cliente.setNome(requestDTO.getNome());
        cliente.setEmail(requestDTO.getEmail());
        cliente.setTelefone(requestDTO.getTelefone());
        cliente.setCpf(requestDTO.getCpf());
        cliente.setEndereco(requestDTO.getEndereco());
        
        Cliente clienteAtualizado = clienteRepository.save(cliente);
        return mapearParaResponseDTO(clienteAtualizado);
    }
    
    @Transactional
    public void desativarCliente(Long id) {
        Cliente cliente = clienteRepository.findByIdAndStatusTrue(id)
                .orElseThrow(() -> new BusinessException("Cliente nao encontrado ou ja inativo"));
        
        cliente.setStatus(false);
        clienteRepository.save(cliente);
    }
    
    private void validarEmailUnico(String email, Long id) {
        boolean emailExiste = (id == null) 
            ? clienteRepository.existsByEmail(email)
            : clienteRepository.existsByEmailAndIdNot(email, id);
            
        if (emailExiste) {
            throw new BusinessException("Email ja esta em uso por outro cliente");
        }
    }
    
    private void validarCpfUnico(String cpf, Long id) {
        boolean cpfExiste = (id == null)
            ? clienteRepository.existsByCpf(cpf)
            : clienteRepository.existsByCpfAndIdNot(cpf, id);
            
        if (cpfExiste) {
            throw new BusinessException("CPF ja esta em uso por outro cliente");
        }
    }
    
    private ClienteResponseDTO mapearParaResponseDTO(Cliente cliente) {
        return new ClienteResponseDTO(
            cliente.getId(),
            cliente.getNome(),
            cliente.getEmail(),
            cliente.getTelefone(),
            cliente.getCpf(),
            cliente.getEndereco(),
            cliente.getStatus(),
            cliente.getDataCadastro()
        );
    }
}