import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { HistorialVehiculoService } from '../../../core/services/historial-vehiculo.service';
import { VehiculoService } from '../../../core/services/vehiculo.service';
import { HistorialVehiculo } from '../../../core/models/historial-vehiculo.model';
import { Vehiculo } from '../../../core/models/vehiculo.model';

@Component({
  selector: 'app-historial',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule],
  templateUrl: './historial.component.html',
  styleUrl: '../recepcion-shared.scss',
})
export class HistorialComponent implements OnInit {
  private readonly historialService = inject(HistorialVehiculoService);
  private readonly vehiculoService = inject(VehiculoService);
  private readonly fb = inject(FormBuilder);

  registros = signal<HistorialVehiculo[]>([]);
  vehiculosDisponibles = signal<Vehiculo[]>([]);
  totalElements = signal(0);
  totalPages = signal(0);
  page = signal(0);
  size = signal(10);
  sortField = signal('id');
  sortDir = signal<'asc' | 'desc'>('desc');
  searchTerm = signal('');
  mostrarFormulario = signal(false);
  editandoId = signal<number | null>(null);
  cargando = signal(false);

  form = this.fb.nonNullable.group({
    vehiculoId: [0, [Validators.required, Validators.min(1)]],
    fechaServicio: ['', Validators.required],
    tipoServicio: ['', [Validators.required, Validators.maxLength(60)]],
    descripcion: [''],
    kilometraje: [0],
    costo: [0],
    mecanicoResponsable: [''],
  });

  ngOnInit(): void {
    this.vehiculoService.listar({ page: 0, size: 200, sort: 'placa,asc' }).subscribe((resp) => {
      this.vehiculosDisponibles.set(resp.content);
    });
    this.cargar();
  }

  cargar(): void {
    this.cargando.set(true);
    this.historialService
      .listar({
        page: this.page(),
        size: this.size(),
        sort: `${this.sortField()},${this.sortDir()}`,
        search: this.searchTerm() ? `tipoServicio~${this.searchTerm()}` : undefined,
      })
      .subscribe({
        next: (resp) => {
          this.registros.set(resp.content);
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
    this.form.reset({ vehiculoId: 0, kilometraje: 0, costo: 0 });
    this.mostrarFormulario.set(true);
  }

  editar(registro: HistorialVehiculo): void {
    this.editandoId.set(registro.id ?? null);
    this.form.patchValue({
      vehiculoId: registro.vehiculoId,
      fechaServicio: registro.fechaServicio,
      tipoServicio: registro.tipoServicio,
      descripcion: registro.descripcion ?? '',
      kilometraje: registro.kilometraje ?? 0,
      costo: registro.costo ?? 0,
      mecanicoResponsable: registro.mecanicoResponsable ?? '',
    });
    this.mostrarFormulario.set(true);
  }

  cancelar(): void {
    this.mostrarFormulario.set(false);
    this.editandoId.set(null);
    this.form.reset({ vehiculoId: 0, kilometraje: 0, costo: 0 });
  }

  guardar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    const payload = this.form.getRawValue() as HistorialVehiculo;
    const id = this.editandoId();
    const request = id ? this.historialService.actualizar(id, payload) : this.historialService.crear(payload);
    request.subscribe(() => {
      this.cancelar();
      this.cargar();
    });
  }

  eliminar(registro: HistorialVehiculo): void {
    if (!registro.id) {
      return;
    }
    if (!confirm('¿Desactivar este registro de historial?')) {
      return;
    }
    this.historialService.eliminar(registro.id).subscribe(() => this.cargar());
  }
}
