package com.lojaesportiva.api.entity;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class EntidadesLombokTest {
    @Test
    void produtoPreservaOsCamposDoContratoRest() {
        ProdutoEsportivoEntity produto = new ProdutoEsportivoEntity();
        produto.setIdProduto(7);
        produto.setNomeProduto("Colete de treino");
        produto.setModalidadeEsportiva("Vôlei");
        produto.setPrecoProduto(new BigDecimal("59.90"));
        produto.setQuantidadeEstoque(18);
        produto.setMarca("Treino");

        assertThat(produto.getIdProduto()).isEqualTo(7);
        assertThat(produto.getNomeProduto()).isEqualTo("Colete de treino");
        assertThat(produto.getModalidadeEsportiva()).isEqualTo("Vôlei");
        assertThat(produto.getPrecoProduto()).isEqualByComparingTo("59.90");
        assertThat(produto.getQuantidadeEstoque()).isEqualTo(18);
        assertThat(produto.getMarca()).isEqualTo("Treino");
    }

    @Test
    void clientePreservaOsCamposDoContratoRest() {
        ClienteEntity cliente = new ClienteEntity();
        cliente.setIdCliente(8);
        cliente.setNomeCliente("Ana do Vôlei");
        cliente.setCpf("900.000.000-02");
        cliente.setTelefone("(11) 90000-0303");
        cliente.setEmail("ana@example.test");

        assertThat(cliente.getIdCliente()).isEqualTo(8);
        assertThat(cliente.getNomeCliente()).isEqualTo("Ana do Vôlei");
        assertThat(cliente.getCpf()).isEqualTo("900.000.000-02");
        assertThat(cliente.getTelefone()).isEqualTo("(11) 90000-0303");
        assertThat(cliente.getEmail()).isEqualTo("ana@example.test");
    }

    @Test
    void vendaPreservaClienteProdutoDataTotalEPagamento() {
        ClienteEntity cliente = new ClienteEntity();
        ProdutoEsportivoEntity produto = new ProdutoEsportivoEntity();
        VendaEntity venda = new VendaEntity();
        venda.setIdVenda(9);
        venda.setCliente(cliente);
        venda.setProdutoEsportivo(produto);
        venda.setDataVenda(LocalDate.of(2026, 12, 1));
        venda.setValorTotal(new BigDecimal("59.90"));
        venda.setFormaPagamento("Pix");

        assertThat(venda.getIdVenda()).isEqualTo(9);
        assertThat(venda.getCliente()).isSameAs(cliente);
        assertThat(venda.getProdutoEsportivo()).isSameAs(produto);
        assertThat(venda.getDataVenda()).isEqualTo(LocalDate.of(2026, 12, 1));
        assertThat(venda.getValorTotal()).isEqualByComparingTo("59.90");
        assertThat(venda.getFormaPagamento()).isEqualTo("Pix");
    }
}
