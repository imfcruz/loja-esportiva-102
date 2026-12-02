package com.lojaesportiva.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.lojaesportiva.api.entity.ProdutoEsportivoEntity;
import com.lojaesportiva.api.service.ProdutoEsportivoService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/produtos")
public class ProdutoEsportivoController {

    private final ProdutoEsportivoService produtoEsportivoService;

    public ProdutoEsportivoController(ProdutoEsportivoService produtoEsportivoService) {
        this.produtoEsportivoService = produtoEsportivoService;
    }

    @PostMapping
    public ProdutoEsportivoEntity salvar(@RequestBody ProdutoEsportivoEntity produto) {
        return produtoEsportivoService.salvar(produto);
    }

    @GetMapping
    public List<ProdutoEsportivoEntity> buscarTodos(
            @RequestParam(required = false) String modalidade) {
        if (modalidade != null && !modalidade.isBlank()) {
            return produtoEsportivoService.buscarPorModalidade(modalidade);
        }
        return produtoEsportivoService.buscar();
    }

    @GetMapping("/{id}")
    public ProdutoEsportivoEntity buscarPorId(@PathVariable Integer id) {
        return produtoEsportivoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ProdutoEsportivoEntity atualizar(
            @PathVariable Integer id,
            @RequestBody ProdutoEsportivoEntity produto) {
        return produtoEsportivoService.atualizar(id, produto);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Integer id) {
        produtoEsportivoService.excluir(id);
    }
}
