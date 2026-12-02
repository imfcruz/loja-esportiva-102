package com.lojaesportiva.api.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.lojaesportiva.api.entity.ClienteEntity;
import com.lojaesportiva.api.entity.ProdutoEsportivoEntity;
import com.lojaesportiva.api.entity.VendaEntity;
import com.lojaesportiva.api.repository.ClienteRepository;
import com.lojaesportiva.api.repository.ProdutoEsportivoRepository;
import com.lojaesportiva.api.repository.VendaRepository;

@Service
public class VendaService {

    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoEsportivoRepository produtoEsportivoRepository;

    public VendaService(
            VendaRepository vendaRepository,
            ClienteRepository clienteRepository,
            ProdutoEsportivoRepository produtoEsportivoRepository) {
        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
        this.produtoEsportivoRepository = produtoEsportivoRepository;
    }

    @Transactional
    public VendaEntity salvar(VendaEntity venda) {
        ClienteEntity cliente = resolverCliente(venda);
        ProdutoEsportivoEntity produto = resolverProduto(venda);

        venda.setCliente(cliente);
        venda.setProdutoEsportivo(produto);

        return vendaRepository.save(venda);
    }

    @Transactional(readOnly = true)
    public List<VendaEntity> buscar() {
        return vendaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public VendaEntity buscarPorId(Integer id) {
        return vendaRepository.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<VendaEntity> buscarPorFormaPagamento(String formaPagamento) {
        return vendaRepository.findByFormaPagamentoIgnoreCase(formaPagamento);
    }

    @Transactional
    public VendaEntity atualizar(Integer id, VendaEntity novosDados) {
        VendaEntity venda = vendaRepository.findById(id).orElse(null);
        if (venda == null) {
            return null;
        }

        ClienteEntity cliente = resolverCliente(novosDados);
        ProdutoEsportivoEntity produto = resolverProduto(novosDados);

        venda.setCliente(cliente);
        venda.setProdutoEsportivo(produto);
        venda.setDataVenda(novosDados.getDataVenda());
        venda.setValorTotal(novosDados.getValorTotal());
        venda.setFormaPagamento(novosDados.getFormaPagamento());

        return vendaRepository.save(venda);
    }

    @Transactional
    public void excluir(Integer id) {
        vendaRepository.deleteById(id);
    }

    private ClienteEntity resolverCliente(VendaEntity venda) {
        if (venda.getCliente() == null || venda.getCliente().getIdCliente() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "idCliente obrigatorio");
        }
        Integer idCliente = venda.getCliente().getIdCliente();
        return clienteRepository.findById(idCliente)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente nao encontrado: " + idCliente));
    }

    private ProdutoEsportivoEntity resolverProduto(VendaEntity venda) {
        if (venda.getProdutoEsportivo() == null || venda.getProdutoEsportivo().getIdProduto() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "idProduto obrigatorio");
        }
        Integer idProduto = venda.getProdutoEsportivo().getIdProduto();
        return produtoEsportivoRepository.findById(idProduto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto nao encontrado: " + idProduto));
    }
}
