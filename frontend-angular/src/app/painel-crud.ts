import { Directive, OnInit, signal } from '@angular/core';
import { Observable, finalize } from 'rxjs';

interface Crud<T, Entrada> {
  listar(filtro?: string): Observable<T[]>;
  cadastrar(dados: Entrada): Observable<T>;
  atualizar(id: number, dados: Entrada): Observable<T>;
  excluir(id: number): Observable<void>;
}

@Directive()
export abstract class PainelCrud<T, Formulario, Entrada> implements OnInit {
  protected abstract readonly recurso: Crud<T, Entrada>;
  protected abstract novo(): Formulario;
  protected abstract preencher(registro: T): Formulario;
  protected abstract dados(): Entrada;
  abstract id(registro: T): number;
  abstract descricao(registro: T): string;
  abstract formulario: Formulario;

  readonly registros = signal<T[]>([]);
  readonly mensagem = signal('');
  readonly erro = signal('');
  readonly ocupado = signal(false);
  readonly carregando = signal(false);
  filtro = '';
  idEdicao: number | null = null;
  private consulta = 0;

  ngOnInit() { this.listar(); }

  listar() {
    const consulta = ++this.consulta;
    this.carregando.set(true);
    this.erro.set('');
    this.recurso.listar(this.filtro).subscribe({
      next: itens => {
        if (consulta === this.consulta) {
          this.registros.set(itens);
          this.carregando.set(false);
        }
      },
      error: () => {
        if (consulta === this.consulta) {
          this.registros.set([]);
          this.carregando.set(false);
          this.erro.set('Falha ao consultar a API da loja. Tente atualizar a lista.');
        }
      }
    });
  }

  editar(registro: T) {
    this.idEdicao = this.id(registro);
    this.formulario = this.preencher(registro);
    this.mensagem.set('');
    this.erro.set('');
    document.getElementById('titulo-formulario')?.focus();
  }

  limpar() {
    this.idEdicao = null;
    this.formulario = this.novo();
  }

  salvar() {
    if (this.ocupado()) return;
    const id = this.idEdicao;
    const dados = this.dados();
    const gravacao = id === null ? this.recurso.cadastrar(dados) : this.recurso.atualizar(id, dados);
    this.ocupado.set(true);
    this.mensagem.set('');
    this.erro.set('');
    gravacao.pipe(finalize(() => this.ocupado.set(false))).subscribe({
      next: () => {
        this.limpar();
        this.filtro = '';
        this.mensagem.set(id === null ? 'Cadastro realizado.' : 'Alterações salvas.');
        this.listar();
      },
      error: () => this.erro.set('Falha ao salvar. Confira os campos, os vínculos da venda e a disponibilidade da API. Para clientes, CPF e e-mail devem ser únicos.')
    });
  }

  excluir(registro: T) {
    if (this.ocupado() || !window.confirm('Excluir ' + this.descricao(registro) + '?')) return;
    const id = this.id(registro);
    this.ocupado.set(true);
    this.mensagem.set('');
    this.erro.set('');
    this.recurso.excluir(id).pipe(finalize(() => this.ocupado.set(false))).subscribe({
      next: () => {
        if (this.idEdicao === id) this.limpar();
        this.mensagem.set('Registro excluído.');
        this.listar();
      },
      error: () => this.erro.set('Falha ao excluir. Verifique se há uma venda vinculada ao registro e se a API está disponível.')
    });
  }
}
