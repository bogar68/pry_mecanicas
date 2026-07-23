import { Component, OnInit, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ClienteService } from '../../../core/services/cliente.service';
import { Cliente } from '../../../core/models/cliente.model';

@Component({
  selector: 'app-clientes',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './clientes.component.html',
  styleUrl: '../recepcion-shared.scss',
})
export class ClientesComponent implements OnInit {
  private readonly clienteService = inject(ClienteService);
  private readonly fb = inject(FormBuilder);

  clientes = signal<Cliente[]>([]);
  totalElements = signal(0);
  totalPages = signal(0);
  page = signal(0);
  size = signal(10);
  sortField = signal('id');
  sortDir = signal<'asc' | 'desc'>('asc');
  searchTerm = signal('');
  mostrarFormulario = signal(false);
  editandoId = signal<number | null>(null);
  cargando = signal(false);

  form = this.fb.nonNullable.group({
    tipoIdentificacion: ['CEDULA', Validators.required],
    numeroIdentificacion: ['', [Validators.required, Validators.maxLength(20)]],
    nombres: ['', [Validators.required, Validators.maxLength(100)]],
    apellidos: ['', [Validators.required, Validators.maxLength(100)]],
    telefono: [''],
    email: ['', Validators.email],
    direccion: [''],
  });

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    this.cargando.set(true);
    this.clienteService
      .listar({
        page: this.page(),
        size: this.size(),
        sort: `${this.sortField()},${this.sortDir()}`,
        search: this.searchTerm() ? `nombres~${this.searchTerm()}` : undefined,
      })
      .subscribe({
        next: (resp) => {
          this.clientes.set(resp.content);
          this.totalElements.set(resp.totalElements);
          this.totalPages.set(resp.totalPages);
          this.cargando.set(false);
        },
        error: () => this.cargando.set(false),
      });
  }

  buscar(valor: string): void {
    this.searchTerm.set(valor);
    this.page.set(0);
    this.cargar();
  }

  ordenarPor(campo: string): void {
    if (this.sortField() === campo) {
      this.sortDir.set(this.sortDir() === 'asc' ? 'desc' : 'asc');
    } else {
      this.sortField.set(campo);
      this.sortDir.set('asc');
    }
    this.cargar();
  }

  irAPagina(nuevaPagina: number): void {
    if (nuevaPagina < 0 || nuevaPagina >= this.totalPages()) {
      return;
    }
    this.page.set(nuevaPagina);
    this.cargar();
  }

  abrirNuevo(): void {
    this.editandoId.set(null);
    this.form.reset({ tipoIdentificacion: 'CEDULA' });
    this.mostrarFormulario.set(true);
  }

  editar(cliente: Cliente): void {
    this.editandoId.set(cliente.id ?? null);
    this.form.patchValue({
      tipoIdentificacion: cliente.tipoIdentificacion,
      numeroIdentificacion: cliente.numeroIdentificacion,
      nombres: cliente.nombres,
      apellidos: cliente.apellidos,
      telefono: cliente.telefono ?? '',
      email: cliente.email ?? '',
      direccion: cliente.direccion ?? '',
    });
    this.mostrarFormulario.set(true);
  }

  cancelar(): void {
    this.mostrarFormulario.set(false);
    this.editandoId.set(null);
    this.form.reset({ tipoIdentificacion: 'CEDULA' });
  }

  guardar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    const payload = this.form.getRawValue() as Cliente;
    const id = this.editandoId();
    const request = id ? this.clienteService.actualizar(id, payload) : this.clienteService.crear(payload);
    request.subscribe(() => {
      this.cancelar();
      this.cargar();
    });
  }

  eliminar(cliente: Cliente): void {
    if (!cliente.id) {
      return;
    }
    if (!confirm(`¿Desactivar al cliente ${cliente.nombres} ${cliente.apellidos}?`)) {
      return;
    }
    this.clienteService.eliminar(cliente.id).subscribe(() => this.cargar());
  }
}
