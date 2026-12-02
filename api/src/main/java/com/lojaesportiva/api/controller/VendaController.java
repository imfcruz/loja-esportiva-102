package com.lojaesportiva.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.lojaesportiva.api.entity.VendaEntity;
import com.lojaesportiva.api.service.VendaService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/vendas")
public class VendaController {

    private final VendaService vendaService;

    public VendaController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    @PostMapping
    public VendaEntity salvar(@RequestBody VendaEntity venda) {
        return vendaService.salvar(venda);
    }

    @GetMapping
    public List<VendaEntity> buscarTodos(
            @RequestParam(required = false) String formaPagamento) {
        if (formaPagamento != null && !formaPagamento.isBlank()) {
            return vendaService.buscarPorFormaPagamento(formaPagamento);
        }
        return vendaService.buscar();
    }

    @GetMapping("/{id}")
    public VendaEntity buscarPorId(@PathVariable Integer id) {
        return vendaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public VendaEntity atualizar(
            @PathVariable Integer id,
            @RequestBody VendaEntity venda) {
        return vendaService.atualizar(id, venda);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Integer id) {
        vendaService.excluir(id);
    }
}
