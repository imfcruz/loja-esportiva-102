import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Cliente, PedidoVenda, Produto, Venda } from '../models/loja';

class Recurso<T, Entrada = T> {
  constructor(
    private readonly http: HttpClient,
    private readonly caminho: string,
    private readonly parametro: string
  ) {}

  listar(filtro = '') {
    const params: Record<string, string> = {};
    if (filtro.trim()) params[this.parametro] = filtro.trim();
    return this.http.get<T[]>(this.caminho, { params });
  }

  buscar(id: number) {
    return this.http.get<T>(`${this.caminho}/${id}`);
  }

  cadastrar(dados: Entrada) {
    return this.http.post<T>(this.caminho, dados);
  }

  atualizar(id: number, dados: Entrada) {
    return this.http.put<T>(`${this.caminho}/${id}`, dados);
  }

  excluir(id: number) {
    return this.http.delete<void>(`${this.caminho}/${id}`);
  }
}

@Injectable({ providedIn: 'root' })
export class LojaService {
  private readonly http = inject(HttpClient);
  readonly produtos = new Recurso<Produto>(this.http, '/produtos', 'modalidade');
  readonly clientes = new Recurso<Cliente>(this.http, '/clientes', 'nome');
  readonly vendas = new Recurso<Venda, PedidoVenda>(this.http, '/vendas', 'formaPagamento');
}
