import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Produto } from '../models/loja';
import { LojaService } from '../services/loja';
import { PainelCrud } from '../painel-crud';

@Component({
  selector: 'app-produtos',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './produtos.html',
  styleUrl: './produtos.css'
})
export class Produtos extends PainelCrud<Produto, Produto, Produto> {
  private readonly loja = inject(LojaService);
  protected readonly recurso = this.loja.produtos;
  formulario = this.novo();
  readonly moeda = new Intl.NumberFormat('pt-BR', { style: 'currency', currency: 'BRL' });

  id(registro: Produto) { return registro.idProduto!; }
  descricao(registro: Produto) { return registro.nomeProduto; }

  protected novo(): Produto {
    return { nomeProduto: '', modalidadeEsportiva: '', precoProduto: null, quantidadeEstoque: null, marca: '' };
  }

  protected preencher(registro: Produto): Produto { return { ...registro }; }
  protected dados(): Produto { return this.formulario; }
}
