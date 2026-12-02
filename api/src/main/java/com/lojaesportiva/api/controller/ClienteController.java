package com.lojaesportiva.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.lojaesportiva.api.entity.ClienteEntity;
import com.lojaesportiva.api.service.ClienteService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ClienteEntity salvar(@RequestBody ClienteEntity cliente) {
        return clienteService.salvar(cliente);
    }

    @GetMapping
    public List<ClienteEntity> buscarTodos(
            @RequestParam(required = false) String nome) {
        if (nome != null && !nome.isBlank()) {
            return clienteService.buscarPorNome(nome);
        }
        return clienteService.buscar();
    }

    @GetMapping("/{id}")
    public ClienteEntity buscarPorId(@PathVariable Integer id) {
        return clienteService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ClienteEntity atualizar(
            @PathVariable Integer id,
            @RequestBody ClienteEntity cliente) {
        return clienteService.atualizar(id, cliente);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Integer id) {
        clienteService.excluir(id);
    }
}
