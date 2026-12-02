# Loja de Artigos Esportivos • Caso 102

**Fernando Camargo da Cruz** · Sistema de controle de produtos esportivos, clientes e vendas.

| Pasta | Conteúdo |
| --- | --- |
| [api](api) | Spring Boot 3.3.5, Spring Data JPA, Lombok, MySQL e interface original integrada ao Thymeleaf |
| [frontend-angular](frontend-angular) | Angular e Angular CLI 22.2.5, formulários, filtros e serviço HTTP para as três entidades |
| [docs](docs) | [Estudo de caso](docs/caso-102.md), [coleção Postman](docs/loja-102.postman_collection.json) e evidências |

## Executar no Windows

Instale JDK 17, MySQL Server 8 e Node.js 24. A combinação usada no projeto foi Node 24.22.3 e Angular CLI 22.2.5. Abra dois terminais PowerShell na raiz do repositório.

1. **Prepare o MySQL.** No MySQL Workbench, abra e execute o arquivo `api/database/102_loja_artigos_esportivos.sql` em uma instância de testes. **Esse roteiro da recuperação apaga e recria o banco `loja_artigos_esportivos_102`. Execute-o apenas para inicializar ou restaurar os dados de demonstração.** Se você já tem o banco da primeira etapa com as três tabelas e a coluna marca, pode usá-lo diretamente.
2. **Inicie o Spring Boot.** No primeiro terminal, informe um usuário do seu MySQL que tenha acesso a esse banco. No exemplo abaixo, substitua `root` pelo seu usuário, se necessário. O PowerShell solicitará a senha sem exibi-la.

   ```powershell
   cd api
   $env:DB_USER = "root"
   $env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "Senha do MySQL" -AsSecureString)).Password
   .\mvnw.cmd clean verify
   .\mvnw.cmd spring-boot:run
   ```

   Abra a [interface Thymeleaf](http://127.0.0.1:8080/). A API também responde em [produtos](http://127.0.0.1:8080/produtos), [clientes](http://127.0.0.1:8080/clientes) e [vendas](http://127.0.0.1:8080/vendas).

3. **Inicie o Angular.** Mantenha o primeiro terminal aberto. No segundo, execute:

   ```powershell
   cd frontend-angular
   npm.cmd ci
   npm.cmd start
   ```

   Abra a [interface Angular](http://127.0.0.1:4200/). O proxy encaminha as chamadas ao Spring na porta 8080. Para conferir o build de produção, execute `npm.cmd run build`.

## Conferir a integração

Cadastre um produto e um cliente. Na aba Vendas, selecione ambos e registre uma venda. Abra a outra interface, confira os mesmos dados, altere a forma de pagamento e filtre a lista. Exclua primeiro a venda e depois os cadastros associados.

No Postman, importe a [coleção](docs/loja-102.postman_collection.json), abra o **Collection Runner** e execute a coleção inteira em ordem. Ela guarda os IDs gerados, confere os filtros e os relacionamentos e exclui seus próprios registros no fim. O relatório obtido com o executor Newman está em [docs/resultado-postman.json](docs/resultado-postman.json).

## Evidências obtidas

Os três testes das entidades Lombok passaram. A coleção executou 24 requisições e 46 verificações sem falhas. O [registro das operações no navegador](docs/crud-navegador.json) e os [14 prints das duas interfaces](docs/telas/README.md) documentam o CRUD executado sobre MySQL 8.0.41.
