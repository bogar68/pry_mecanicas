import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  template: `
    <div class="app-shell">
      <aside class="sidebar">
        <h1 class="brand">Taller<span>Car</span></h1>
        <nav>
          <a routerLink="/recepcion/clientes" routerLinkActive="active">Clientes</a>
          <a routerLink="/recepcion/vehiculos" routerLinkActive="active">Vehiculos</a>
          <a routerLink="/recepcion/historial" routerLinkActive="active">Historial</a>
          <a routerLink="/recepcion/agenda" routerLinkActive="active">Agenda</a>
          <a routerLink="/recepcion/ordenes" routerLinkActive="active">Ordenes de Trabajo</a>
        </nav>
      </aside>
      <main class="content">
        <router-outlet />
      </main>
    </div>
  `,
  styleUrl: './app.component.scss',
})
export class AppComponent {}
