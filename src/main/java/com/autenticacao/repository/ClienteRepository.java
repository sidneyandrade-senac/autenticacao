package com.autenticacao.repository;

import com.autenticacao.entity.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    boolean existsByEmail(String email);
    
    boolean existsByCpf(String cpf);
    
    boolean existsByEmailAndIdNot(String email, Long id);
    
    boolean existsByCpfAndIdNot(String cpf, Long id);
    
    Optional<Cliente> findByIdAndStatusTrue(Long id);
    
    Page<Cliente> findByStatusTrue(Pageable pageable);
}