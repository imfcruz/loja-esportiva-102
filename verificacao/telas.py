"""Execute com o banco de demonstração e os servidores 8080 e 4200 ativos."""
from datetime import datetime, timezone
from pathlib import Path
import json
import os
import re

from playwright.sync_api import sync_playwright, expect

DOCS = Path(__file__).resolve().parents[1] / "docs"
ORIGEM = "http://127.0.0.1"
resultados = []


def executar(navegador, nome, porta):
    angular = nome == "angular"
    pasta = DOCS / "telas" / f"{nome}-{porta}"
    pasta.mkdir(parents=True, exist_ok=True)
    pagina = navegador.new_page(viewport={"width": 1366, "height": 790}, locale="pt-BR")
    pagina.on("dialog", lambda dialog: dialog.accept())
    erros_js = []
    pagina.on("pageerror", lambda erro: erros_js.append(str(erro)))
    pagina.goto(f"{ORIGEM}:{porta}/", wait_until="networkidle")
    expect(pagina.get_by_text("Bola Oficial Campo Pro", exact=True).first).to_be_visible()
    sufixo = "Verde" if angular else "Azul"
    produto = "Colete de treino " + sufixo
    cliente = "Ana do Vôlei " + sufixo
    email = "ana." + sufixo.lower() + "@example.test"
    cpf = "900.000.000-" + ("01" if angular else "02")

    def captura(arquivo):
        pagina.screenshot(path=pasta / (arquivo + ".png"), full_page=True, animations="disabled")

    def aba(recurso):
        if angular:
            pagina.locator("nav").get_by_role("button", name=recurso.capitalize(), exact=True).click()
            return pagina.locator("app-" + recurso)
        pagina.locator(f'[data-tab="{recurso}"]').click()
        return pagina.locator("#tab-" + recurso)

    def acao(botao, metodo, recurso):
        caminho = re.compile(r"/" + recurso + r"(/\d+)?(\?.*)?$")
        with pagina.expect_response(lambda r: r.request.method == metodo and caminho.search(r.url)) as chamada:
            botao.click()
        resposta = chamada.value
        assert resposta.ok, (resposta.url, resposta.status, resposta.text())
        resultados.append({"interface": nome, "metodo": metodo, "url": resposta.url, "status": resposta.status})
        return resposta

    def salvar(painel, recurso, metodo):
        botao = painel.locator('form').first.locator('button[type="submit"]')
        return acao(botao, metodo, recurso).json()

    def preencher(painel, campos):
        for campo, valor in campos.items():
            painel.locator("#" + campo).fill(valor)

    def linha(painel, texto):
        return painel.locator("tbody tr").filter(has_text=texto)

    def escolher_por_texto(elemento, texto):
        opcao = elemento.locator("option").filter(has_text=texto)
        expect(opcao).to_have_count(1)
        elemento.select_option(label=opcao.inner_text())

    def filtrar(painel, recurso, texto):
        campo = {"produtos": "filtro-modalidade", "clientes": "filtro-cliente", "vendas": "filtro-pagamento"}[recurso]
        campo = painel.locator("#filtro" if angular else "#" + campo)
        campo.fill(texto)
        label = "Buscar" if recurso == "clientes" and not angular else "Filtrar"
        acao(painel.get_by_role("button", name=label, exact=True), "GET", recurso)

    produtos = aba("produtos")
    captura("01-listagem")
    preencher(produtos, {"nomeProduto": produto, "modalidadeEsportiva": "Vôlei", "marca": "Treino",
                         "precoProduto": "59.90", "quantidadeEstoque": "18"})
    p = salvar(produtos, "produtos", "POST")
    expect(linha(produtos, produto)).to_contain_text("18")
    captura("02-produto-cadastrado")
    filtrar(produtos, "produtos", "Vôlei")
    expect(produtos.locator("tbody tr")).to_have_count(1)
    linha(produtos, produto).get_by_role("button", name="Editar").click()
    expect(produtos.locator("#nomeProduto")).to_have_value(produto)
    preencher(produtos, {"quantidadeEstoque": "20"})
    captura("03-edicao-produto")
    assert salvar(produtos, "produtos", "PUT")["quantidadeEstoque"] == 20
    expect(linha(produtos, produto)).to_contain_text("20")

    clientes = aba("clientes")
    preencher(clientes, {"nomeCliente": cliente, "cpf": cpf, "telefone": "(11) 90000-0202", "email": email})
    c = salvar(clientes, "clientes", "POST")
    expect(linha(clientes, cliente)).to_be_visible()
    filtrar(clientes, "clientes", cliente)
    linha(clientes, cliente).get_by_role("button", name="Editar").click()
    expect(clientes.locator("#nomeCliente")).to_have_value(cliente)
    clientes.locator("#telefone").fill("(11) 90000-0303")
    assert salvar(clientes, "clientes", "PUT")["telefone"] == "(11) 90000-0303"
    expect(linha(clientes, cliente)).to_contain_text("90000-0303")
    captura("04-cliente-atualizado")

    vendas = aba("vendas")
    escolher_por_texto(vendas.locator("#idCliente" if angular else "#venda-cliente"), cliente)
    escolher_por_texto(vendas.locator("#idProduto" if angular else "#venda-produto"), produto)
    preencher(vendas, {"dataVenda": "2026-12-01", "valorTotal": "59.90"})
    vendas.locator("#formaPagamento").select_option("Pix")
    v = salvar(vendas, "vendas", "POST")
    assert v["cliente"]["idCliente"] == c["idCliente"]
    assert v["produtoEsportivo"]["idProduto"] == p["idProduto"]
    expect(linha(vendas, cliente)).to_contain_text(produto)
    captura("05-venda-vinculada")
    linha(vendas, cliente).get_by_role("button", name="Editar").click()
    expect(vendas.locator("#dataVenda")).to_have_value("2026-12-01")
    vendas.locator("#formaPagamento").select_option("Dinheiro")
    assert salvar(vendas, "vendas", "PUT")["formaPagamento"] == "Dinheiro"
    filtrar(vendas, "vendas", "Dinheiro")
    expect(linha(vendas, cliente)).to_contain_text("Dinheiro")
    captura("06-venda-filtrada")
    outra_porta = 8080 if angular else 4200
    espelho = pagina.request.get(f"{ORIGEM}:{outra_porta}/vendas/{v['idVenda']}").json()
    assert espelho["idVenda"] == v["idVenda"] and espelho["formaPagamento"] == "Dinheiro"
    for recurso, busca, chave, registro in [
        ("vendas", cliente, "idVenda", v), ("clientes", cliente, "idCliente", c), ("produtos", produto, "idProduto", p)
    ]:
        painel = aba(recurso)
        botao = linha(painel, busca).get_by_role("button", name="Excluir")
        acao(botao, "DELETE", recurso)
        expect(linha(painel, busca)).to_have_count(0)
        registros = pagina.request.get(f"{ORIGEM}:8080/{recurso}").json()
        assert all(item[chave] != registro[chave] for item in registros)
        if recurso == "vendas":
            captura("07-venda-excluida")
    assert not erros_js, erros_js
    pagina.close()


if __name__ == "__main__":
    with sync_playwright() as pw:
        with pw.chromium.launch(executable_path=os.getenv("CHROMIUM_PATH") or None, args=["--no-sandbox"]) as browser:
            executar(browser, "thymeleaf", 8080)
            executar(browser, "angular", 4200)
    (DOCS / "crud-navegador.json").write_text(json.dumps({
        "terminoUtc": datetime.now(timezone.utc).isoformat(), "requisicoesObservadas": resultados
    }, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
