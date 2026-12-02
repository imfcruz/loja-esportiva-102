DROP DATABASE IF EXISTS loja_artigos_esportivos_102;
CREATE DATABASE loja_artigos_esportivos_102
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE loja_artigos_esportivos_102;

CREATE TABLE ProdutoEsportivo (
    idProduto INT AUTO_INCREMENT PRIMARY KEY,
    nomeProduto VARCHAR(120) NOT NULL,
    modalidadeEsportiva VARCHAR(80) NOT NULL,
    precoProduto DECIMAL(10, 2) NOT NULL,
    quantidadeEstoque INT NOT NULL
);

CREATE TABLE Cliente (
    idCliente INT AUTO_INCREMENT PRIMARY KEY,
    nomeCliente VARCHAR(120) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE
);

CREATE TABLE Venda (
    idVenda INT AUTO_INCREMENT PRIMARY KEY,
    idCliente INT NOT NULL,
    idProduto INT NOT NULL,
    dataVenda DATE NOT NULL,
    valorTotal DECIMAL(10, 2) NOT NULL,
    formaPagamento VARCHAR(40) NOT NULL,
    CONSTRAINT fk_venda_cliente FOREIGN KEY (idCliente) REFERENCES Cliente(idCliente),
    CONSTRAINT fk_venda_produto FOREIGN KEY (idProduto) REFERENCES ProdutoEsportivo(idProduto)
);

ALTER TABLE ProdutoEsportivo
    ADD COLUMN marca VARCHAR(60) NULL;

INSERT INTO ProdutoEsportivo (nomeProduto, modalidadeEsportiva, precoProduto, quantidadeEstoque, marca) VALUES
    ('Bola Oficial Campo Pro', 'Futebol', 189.90, 25, 'Penalty'),
    ('Tenis Corrida Performance', 'Corrida', 449.90, 14, 'Asics'),
    ('Raquete Tenis Carbono', 'Tenis', 620.00, 8, 'Wilson'),
    ('Luva Boxe 12oz', 'Boxe', 210.50, 12, 'Everlast');

INSERT INTO Cliente (nomeCliente, cpf, telefone, email) VALUES
    ('Lucas Mendes', '111.222.333-44', '(11) 98765-1111', 'lucas.mendes@email.com'),
    ('Mariana Oliveira', '222.333.444-55', '(11) 98765-2222', 'mariana.oliveira@email.com'),
    ('Rafael Costa', '333.444.555-66', '(11) 98765-3333', 'rafael.costa@email.com'),
    ('Beatriz Santos', '444.555.666-77', '(11) 98765-4444', 'beatriz.santos@email.com');

INSERT INTO Venda (idCliente, idProduto, dataVenda, valorTotal, formaPagamento) VALUES
    (1, 1, '2026-11-10', 189.90, 'Pix'),
    (2, 2, '2026-11-12', 449.90, 'Cartao de Credito'),
    (3, 3, '2026-11-15', 620.00, 'Cartao de Debito'),
    (4, 4, '2026-11-18', 210.50, 'Pix');

UPDATE ProdutoEsportivo
SET precoProduto = 429.90, quantidadeEstoque = 13
WHERE idProduto = 2;

UPDATE Cliente
SET telefone = '(11) 99999-1111'
WHERE idCliente = 1;

UPDATE Venda
SET formaPagamento = 'Cartao de Credito'
WHERE idVenda = 1;

DELETE FROM Venda WHERE idVenda = 4;
DELETE FROM ProdutoEsportivo WHERE idProduto = 4;
DELETE FROM Cliente WHERE idCliente = 4;

SELECT idProduto, nomeProduto, modalidadeEsportiva, precoProduto, marca
FROM ProdutoEsportivo;

SELECT nomeProduto, modalidadeEsportiva, precoProduto, quantidadeEstoque
FROM ProdutoEsportivo
WHERE precoProduto >= 200.00
ORDER BY precoProduto DESC;

SELECT idCliente, nomeCliente, telefone, email
FROM Cliente;

SELECT nomeCliente, cpf, email
FROM Cliente
WHERE nomeCliente LIKE '%a%'
ORDER BY nomeCliente ASC;

SELECT idVenda, idCliente, idProduto, dataVenda, valorTotal, formaPagamento
FROM Venda;

SELECT v.idVenda, c.nomeCliente, p.nomeProduto, v.dataVenda, v.valorTotal, v.formaPagamento
FROM Venda v
INNER JOIN Cliente c ON v.idCliente = c.idCliente
INNER JOIN ProdutoEsportivo p ON v.idProduto = p.idProduto
WHERE v.valorTotal > 200.00
ORDER BY v.dataVenda DESC;
