package com.lojaesportiva.api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lojaesportiva.api.entity.ProdutoEsportivoEntity;
import com.lojaesportiva.api.repository.ProdutoEsportivoRepository;

@Service
public class ProdutoEsportivoService {

    private final ProdutoEsportivoRepository produtoEsportivoRepository;

    public ProdutoEsportivoService(ProdutoEsportivoRepository produtoEsportivoRepository) {
        this.produtoEsportivoRepository = produtoEsportivoRepository;
    }

    @Transactional
    public ProdutoEsportivoEntity salvar(ProdutoEsportivoEntity produto) {
        return produtoEsportivoRepository.save(produto);
    }

    @Transactional(readOnly = true)
    public List<ProdutoEsportivoEntity> buscar() {
        return produtoEsportivoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public ProdutoEsportivoEntity buscarPorId(Integer id) {
        return produtoEsportivoRepository.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<ProdutoEsportivoEntity> buscarPorModalidade(String modalidadeEsportiva) {
        return produtoEsportivoRepository.findByModalidadeEsportivaIgnoreCase(modalidadeEsportiva);
    }

    @Transactional
    public ProdutoEsportivoEntity atualizar(Integer id, ProdutoEsportivoEntity novosDados) {
        ProdutoEsportivoEntity produto = produtoEsportivoRepository.findById(id).orElse(null);
        if (produto == null) {
            return null;
        }

        produto.setNomeProduto(novosDados.getNomeProduto());
        produto.setModalidadeEsportiva(novosDados.getModalidadeEsportiva());
        produto.setPrecoProduto(novosDados.getPrecoProduto());
        produto.setQuantidadeEstoque(novosDados.getQuantidadeEstoque());
        produto.setMarca(novosDados.getMarca());

        return produtoEsportivoRepository.save(produto);
    }

    @Transactional
    public void excluir(Integer id) {
        produtoEsportivoRepository.deleteById(id);
    }
}
