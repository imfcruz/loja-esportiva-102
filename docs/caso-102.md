# Caso 102 — Sistema de Controle de Loja de Artigos Esportivos

A loja cadastra os artigos que comercializa, identifica os clientes e registra qual produto foi vendido a qual cliente, em que data, por qual valor e com qual forma de pagamento. O estudo de caso utiliza três tabelas.

| Tabela | Chave primária | Demais campos |
| --- | --- | --- |
| ProdutoEsportivo | idProduto | nomeProduto, modalidadeEsportiva, precoProduto, quantidadeEstoque e marca |
| Cliente | idCliente | nomeCliente, cpf, telefone e email |
| Venda | idVenda | idCliente, idProduto, dataVenda, valorTotal e formaPagamento |

Cada venda referencia um único cliente e um único produto. Cada cliente ou produto pode aparecer em várias vendas. O banco exige CPF e e-mail únicos e impede a exclusão de um cadastro ainda vinculado a uma venda. O campo opcional `marca` foi acrescentado por `ALTER TABLE` na primeira etapa. O valor da venda fica registrado separadamente do preço do produto.

O [SQL original](../api/database/102_loja_artigos_esportivos.sql) contém a criação das tabelas e das chaves, a alteração de estrutura, as operações de inserção, atualização e exclusão e as seis consultas da recuperação. Ao executar esse roteiro em uma base de demonstração, restam três produtos, três clientes e três vendas.

## Operações da API

| Recurso | Pesquisa na listagem | Corpo de uma venda |
| --- | --- | --- |
| /produtos | modalidade (correspondência exata, ignorando maiúsculas) | — |
| /clientes | nome (trecho do nome, ignorando maiúsculas) | — |
| /vendas | formaPagamento (correspondência exata, ignorando maiúsculas) | cliente.idCliente, produtoEsportivo.idProduto, dataVenda, valorTotal e formaPagamento |

Cada recurso aceita GET e POST no caminho da coleção e GET, PUT e DELETE em /{id}. As duas interfaces utilizam esses mesmos contratos. O Java gera os identificadores pelo mecanismo de identidade do MySQL.
