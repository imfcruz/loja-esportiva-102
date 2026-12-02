import { Component, signal } from '@angular/core';
import { Produtos } from './produtos/produtos';
import { Clientes } from './clientes/clientes';
import { Vendas } from './vendas/vendas';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [Produtos, Clientes, Vendas],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  readonly abas = ['Produtos', 'Clientes', 'Vendas'] as const;
  readonly aba = signal<typeof this.abas[number]>('Produtos');
}
