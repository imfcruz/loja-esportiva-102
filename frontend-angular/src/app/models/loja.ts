export interface Produto {
  idProduto?: number;
  nomeProduto: string;
  modalidadeEsportiva: string;
  precoProduto: number | null;
  quantidadeEstoque: number | null;
  marca: string | null;
}

export interface Cliente {
  idCliente?: number;
  nomeCliente: string;
  cpf: string;
  telefone: string;
  email: string;
}

export interface DadosVenda {
  dataVenda: string;
  valorTotal: number | null;
  formaPagamento: string;
}

export interface Venda extends DadosVenda {
  idVenda: number;
  cliente: Cliente;
  produtoEsportivo: Produto;
}

export interface PedidoVenda extends DadosVenda {
  cliente: { idCliente: number };
  produtoEsportivo: { idProduto: number };
}
