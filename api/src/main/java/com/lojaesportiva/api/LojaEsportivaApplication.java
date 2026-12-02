package com.lojaesportiva.api;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.lojaesportiva.api.entity.ClienteEntity;
import com.lojaesportiva.api.entity.ProdutoEsportivoEntity;
import com.lojaesportiva.api.entity.VendaEntity;
import com.lojaesportiva.api.repository.ClienteRepository;
import com.lojaesportiva.api.repository.ProdutoEsportivoRepository;
import com.lojaesportiva.api.repository.VendaRepository;

@SpringBootApplication
public class LojaEsportivaApplication {

    public static void main(String[] args) {
        SpringApplication.run(LojaEsportivaApplication.class, args);
    }

    @Bean
    CommandLineRunner seedDadosIniciais(
            ProdutoEsportivoRepository produtoRepo,
            ClienteRepository clienteRepo,
            VendaRepository vendaRepo) {
        return args -> {
            if (produtoRepo.count() > 0 || clienteRepo.count() > 0) {
                return;
            }

            ProdutoEsportivoEntity p1 = new ProdutoEsportivoEntity();
            p1.setNomeProduto("Bola Oficial Campo Pro");
            p1.setModalidadeEsportiva("Futebol");
            p1.setPrecoProduto(new BigDecimal("189.90"));
            p1.setQuantidadeEstoque(25);
            p1.setMarca("Penalty");
            p1 = produtoRepo.save(p1);

            ProdutoEsportivoEntity p2 = new ProdutoEsportivoEntity();
            p2.setNomeProduto("Tenis Corrida Performance");
            p2.setModalidadeEsportiva("Corrida");
            p2.setPrecoProduto(new BigDecimal("449.90"));
            p2.setQuantidadeEstoque(14);
            p2.setMarca("Asics");
            p2 = produtoRepo.save(p2);

            ProdutoEsportivoEntity p3 = new ProdutoEsportivoEntity();
            p3.setNomeProduto("Raquete Tenis Carbono");
            p3.setModalidadeEsportiva("Tenis");
            p3.setPrecoProduto(new BigDecimal("620.00"));
            p3.setQuantidadeEstoque(8);
            p3.setMarca("Wilson");
            p3 = produtoRepo.save(p3);

            ClienteEntity c1 = new ClienteEntity();
            c1.setNomeCliente("Lucas Mendes");
            c1.setCpf("111.222.333-44");
            c1.setTelefone("(11) 98765-1111");
            c1.setEmail("lucas.mendes@email.com");
            c1 = clienteRepo.save(c1);

            ClienteEntity c2 = new ClienteEntity();
            c2.setNomeCliente("Mariana Oliveira");
            c2.setCpf("222.333.444-55");
            c2.setTelefone("(11) 98765-2222");
            c2.setEmail("mariana.oliveira@email.com");
            c2 = clienteRepo.save(c2);

            ClienteEntity c3 = new ClienteEntity();
            c3.setNomeCliente("Rafael Costa");
            c3.setCpf("333.444.555-66");
            c3.setTelefone("(11) 98765-3333");
            c3.setEmail("rafael.costa@email.com");
            c3 = clienteRepo.save(c3);

            VendaEntity v1 = new VendaEntity();
            v1.setCliente(c1);
            v1.setProdutoEsportivo(p1);
            v1.setDataVenda(LocalDate.of(2026, 11, 10));
            v1.setValorTotal(new BigDecimal("189.90"));
            v1.setFormaPagamento("Pix");
            vendaRepo.save(v1);

            VendaEntity v2 = new VendaEntity();
            v2.setCliente(c2);
            v2.setProdutoEsportivo(p2);
            v2.setDataVenda(LocalDate.of(2026, 11, 12));
            v2.setValorTotal(new BigDecimal("449.90"));
            v2.setFormaPagamento("Cartao de Credito");
            vendaRepo.save(v2);

            VendaEntity v3 = new VendaEntity();
            v3.setCliente(c3);
            v3.setProdutoEsportivo(p3);
            v3.setDataVenda(LocalDate.of(2026, 11, 15));
            v3.setValorTotal(new BigDecimal("620.00"));
            v3.setFormaPagamento("Cartao de Debito");
            vendaRepo.save(v3);
        };
    }
}
