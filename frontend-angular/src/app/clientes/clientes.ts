import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Cliente } from '../models/loja';
import { LojaService } from '../services/loja';
import { PainelCrud } from '../painel-crud';

@Component({
  selector: 'app-clientes',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './clientes.html',
  styleUrl: './clientes.css'
})
export class Clientes extends PainelCrud<Cliente, Cliente, Cliente> {
  private readonly loja = inject(LojaService);
  protected readonly recurso = this.loja.clientes;
  formulario = this.novo();

  id(registro: Cliente) { return registro.idCliente!; }
  descricao(registro: Cliente) { return registro.nomeCliente; }

  protected novo(): Cliente {
    return { nomeCliente: '', cpf: '', telefone: '', email: '' };
  }

  protected preencher(registro: Cliente): Cliente { return { ...registro }; }
  protected dados(): Cliente { return this.formulario; }
}
