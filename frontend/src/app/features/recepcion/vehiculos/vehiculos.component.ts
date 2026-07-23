import { Component, OnInit, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { VehiculoService } from '../../../core/services/vehiculo.service';
import { ClienteService } from '../../../core/services/cliente.service';
import { Vehiculo } from '../../../core/models/vehiculo.model';
import { Cliente } from '../../../core/models/cliente.model';

@Component({
  selector: 'app-vehiculos',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './vehiculos.component.html',
  styleUrl: '../recepcion-shared.scss',
})
export class VehiculosComponent implements OnInit {
  private readonly vehiculoService = inject(VehiculoService);
  private readonly clienteService = inject(ClienteService);
  private readonly fb = inject(FormBuilder);

  vehiculos = signal<Vehiculo[]>([]);
  clientesDisponibles = signal<Cliente[]>([]);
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
    placa: ['', [Validators.required, Validators.maxLength(15)]],
    marca: ['', [Validators.required, Validators.maxLength(60)]],
    modelo: ['', [Validators.required, Validators.maxLength(60)]],
    anio: [new Date().getFullYear()],
    color: [''],
    tipoVehiculo: [''],
    kilometrajeActual: [0],
    clienteId: [0, [Validators.required, Validators.min(1)]],
  });

  ngOnInit(): void {
    this.cargarClientesDisponibles();
    this.cargar();
  }

  private cargarClientesDisponibles(): void {
    this.clienteService.listar({ page: 0, size: 200, sort: 'nombres,asc' }).subscribe((resp) => {
      this.clientesDisponibles.set(resp.content);
    });
  }

  cargar(): void {
    this.cargando.set(true);
    this.vehiculoService
      .listar({
        page: this.page(),
        size: this.size(),
        sort: `${this.sortField()},${this.sortDir()}`,
        search: this.searchTerm() ? `placa~${this.searchTerm()}` : undefined,
      })
      .subscribe({
        next: (resp) => {
          this.vehiculos.set(resp.content);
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
    this.form.reset({ anio: new Date().getFullYear(), kilometrajeActual: 0, clienteId: 0 });
    this.mostrarFormulario.set(true);
  }

  editar(vehiculo: Vehiculo): void {
    this.editandoId.set(vehiculo.id ?? null);
    this.form.patchValue({
      placa: vehiculo.placa,
      marca: vehiculo.marca,
      modelo: vehiculo.modelo,
      anio: vehiculo.anio,
      color: vehiculo.color ?? '',
      tipoVehiculo: vehiculo.tipoVehiculo ?? '',
      kilometrajeActual: vehiculo.kilometrajeActual ?? 0,
      clienteId: vehiculo.clienteId,
    });
    this.mostrarFormulario.set(true);
  }

  cancelar(): void {
    this.mostrarFormulario.set(false);
    this.editandoId.set(null);
    this.form.reset({ anio: new Date().getFullYear(), kilometrajeActual: 0, clienteId: 0 });
  }

  guardar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    const payload = this.form.getRawValue() as Vehiculo;
    const id = this.editandoId();
    const request = id ? this.vehiculoService.actualizar(id, payload) : this.vehiculoService.crear(payload);
    request.subscribe(() => {
      this.cancelar();
      this.cargar();
    });
  }

  eliminar(vehiculo: Vehiculo): void {
    if (!vehiculo.id) {
      return;
    }
    if (!confirm(`¿Desactivar el vehiculo ${vehiculo.placa}?`)) {
      return;
    }
    this.vehiculoService.eliminar(vehiculo.id).subscribe(() => this.cargar());
  }
}
