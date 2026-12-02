package com.lojaesportiva.api.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Venda")
public class VendaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idVenda")
    private Integer idVenda;

    @ManyToOne(optional = false)
    @JoinColumn(name = "idCliente", nullable = false)
    private ClienteEntity cliente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "idProduto", nullable = false)
    private ProdutoEsportivoEntity produtoEsportivo;

    @Column(name = "dataVenda", nullable = false)
    private LocalDate dataVenda;

    @Column(name = "valorTotal", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorTotal;

    @Column(name = "formaPagamento", nullable = false, length = 40)
    private String formaPagamento;
}
