import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'recepcion/clientes', pathMatch: 'full' },
  {
    path: 'recepcion/clientes',
    loadComponent: () =>
      import('./features/recepcion/clientes/clientes.component').then((m) => m.ClientesComponent),
  },
  {
    path: 'recepcion/vehiculos',
    loadComponent: () =>
      import('./features/recepcion/vehiculos/vehiculos.component').then((m) => m.VehiculosComponent),
  },
  {
    path: 'recepcion/historial',
    loadComponent: () =>
      import('./features/recepcion/historial/historial.component').then((m) => m.HistorialComponent),
  },
  {
    path: 'recepcion/agenda',
    loadComponent: () =>
      import('./features/recepcion/agenda/agenda.component').then((m) => m.AgendaComponent),
  },
  {
    path: 'recepcion/ordenes',
    loadComponent: () =>
      import('./features/recepcion/ordenes/ordenes.component').then((m) => m.OrdenesComponent),
  },
  { path: '**', redirectTo: 'recepcion/clientes' },
];
