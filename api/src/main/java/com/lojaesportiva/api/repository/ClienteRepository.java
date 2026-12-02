package com.lojaesportiva.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lojaesportiva.api.entity.ClienteEntity;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Integer> {

    List<ClienteEntity> findByNomeClienteContainingIgnoreCase(String nomeCliente);
}
