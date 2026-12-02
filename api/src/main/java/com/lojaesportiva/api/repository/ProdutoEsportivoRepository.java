package com.lojaesportiva.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lojaesportiva.api.entity.ProdutoEsportivoEntity;

public interface ProdutoEsportivoRepository extends JpaRepository<ProdutoEsportivoEntity, Integer> {

    List<ProdutoEsportivoEntity> findByModalidadeEsportivaIgnoreCase(String modalidadeEsportiva);
}
