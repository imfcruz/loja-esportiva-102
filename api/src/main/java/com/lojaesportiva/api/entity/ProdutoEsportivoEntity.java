package com.lojaesportiva.api.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "ProdutoEsportivo")
public class ProdutoEsportivoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idProduto")
    private Integer idProduto;

    @Column(name = "nomeProduto", nullable = false, length = 120)
    private String nomeProduto;

    @Column(name = "modalidadeEsportiva", nullable = false, length = 80)
    private String modalidadeEsportiva;

    @Column(name = "precoProduto", nullable = false, precision = 10, scale = 2)
    private BigDecimal precoProduto;

    @Column(name = "quantidadeEstoque", nullable = false)
    private Integer quantidadeEstoque;

    @Column(name = "marca", length = 60)
    private String marca;
}
