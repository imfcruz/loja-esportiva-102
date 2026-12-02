package com.lojaesportiva.api.controller;

import com.lojaesportiva.api.service.ClienteService;
import com.lojaesportiva.api.service.ProdutoEsportivoService;
import com.lojaesportiva.api.service.VendaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class PainelController {
    private final ProdutoEsportivoService produtos;
    private final ClienteService clientes;
    private final VendaService vendas;

    @GetMapping({"/", "/index.html", "/painel"})
    public String inicio(Model model) {
        model.addAttribute("produtos", produtos.buscar());
        model.addAttribute("clientes", clientes.buscar());
        model.addAttribute("vendas", vendas.buscar());
        return "painel";
    }
}
