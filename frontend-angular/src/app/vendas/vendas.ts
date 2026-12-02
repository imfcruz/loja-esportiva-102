import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Cliente, DadosVenda, PedidoVenda, Produto, Venda } from '../models/loja';
import { forkJoin } from 'rxjs';
import { LojaService } from '../services/loja';
import { PainelCrud } from '../painel-crud';

interface FormularioVenda extends DadosVenda {
  idCliente: number | null;
  idProduto: number | null;
}

@Component({
  selector: 'app-vendas',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './vendas.html',
  styleUrl: './vendas.css'
})
export class Vendas extends PainelCrud<Venda, FormularioVenda, PedidoVenda> {
  private readonly loja = inject(LojaService);
  protected readonly recurso = this.loja.vendas;
  formulario = this.novo();
  readonly moeda = new Intl.NumberFormat('pt-BR', { style: 'currency', currency: 'BRL' });

  id(registro: Venda) { return registro.idVenda!; }
  descricao(registro: Venda) { return 'a venda #' + registro.idVenda; }

  readonly clientes = signal<Cliente[]>([]);
  readonly produtos = signal<Produto[]>([]);
  readonly falhaOpcoes = signal(false);

  override ngOnInit() {
    super.ngOnInit();
    this.carregarOpcoes();
  }

  carregarOpcoes() {
    this.falhaOpcoes.set(false);
    forkJoin({ clientes: this.loja.clientes.listar(), produtos: this.loja.produtos.listar() }).subscribe({
      next: dados => {
        this.clientes.set(dados.clientes);
        this.produtos.set(dados.produtos);
      },
      error: () => this.falhaOpcoes.set(true)
    });
  }

  selecionarProduto(id: number | null) {
    this.formulario.idProduto = id;
    const produto = this.produtos().find(item => item.idProduto === id);
    if (produto) this.formulario.valorTotal = produto.precoProduto;
  }

  protected novo(): FormularioVenda {
    const hoje = new Date();
    const local = new Date(hoje.getTime() - hoje.getTimezoneOffset() * 60000);
    return { idCliente: null, idProduto: null, dataVenda: local.toISOString().slice(0, 10), valorTotal: null, formaPagamento: 'Pix' };
  }

  protected preencher(venda: Venda): FormularioVenda {
    return {
      idCliente: venda.cliente.idCliente!, idProduto: venda.produtoEsportivo.idProduto!,
      dataVenda: venda.dataVenda, valorTotal: venda.valorTotal, formaPagamento: venda.formaPagamento
    };
  }

  protected dados(): PedidoVenda {
    const { idCliente, idProduto, dataVenda, valorTotal, formaPagamento } = this.formulario;
    return { cliente: { idCliente: idCliente! }, produtoEsportivo: { idProduto: idProduto! }, dataVenda, valorTotal, formaPagamento };
  }
}
