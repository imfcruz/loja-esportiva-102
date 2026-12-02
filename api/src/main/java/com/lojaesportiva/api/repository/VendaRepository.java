package com.lojaesportiva.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lojaesportiva.api.entity.VendaEntity;

public interface VendaRepository extends JpaRepository<VendaEntity, Integer> {

    List<VendaEntity> findByFormaPagamentoIgnoreCase(String formaPagamento);
}
