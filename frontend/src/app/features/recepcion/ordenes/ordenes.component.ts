import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormArray, FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { OrdenTrabajoService } from '../../../core/services/orden-trabajo.service';
import { VehiculoService } from '../../../core/services/vehiculo.service';
import { OrdenTrabajo } from '../../../core/models/orden-trabajo.model';
import { Vehiculo } from '../../../core/models/vehiculo.model';

@Component({
  selector: 'app-ordenes',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule],
  templateUrl: './ordenes.component.html',
  styleUrl: '../recepcion-shared.scss',
})
export class OrdenesComponent implements OnInit {
  private readonly ordenService = inject(OrdenTrabajoService);
  private readonly vehiculoService = inject(VehiculoService);
  private readonly fb = inject(FormBuilder);

  ordenes = signal<OrdenTrabajo[]>([]);
  vehiculosDisponibles = signal<Vehiculo[]>([]);
  totalElements = signal(0);
  totalPages = signal(0);
  page = signal(0);
  size = signal(10);
  sortField = signal('fechaIngreso');
  sortDir = signal<'asc' | 'desc'>('desc');
  searchTerm = signal('');
  mostrarFormulario = signal(false);
  editandoId = signal<number | null>(null);
  cargando = signal(false);
  ordenImpresion = signal<OrdenTrabajo | null>(null);

  form = this.fb.nonNullable.group({
    vehiculoId: [0, [Validators.required, Validators.min(1)]],
    fechaIngreso: ['', Validators.required],
    fechaEntregaEstimada: [''],
    kilometrajeIngreso: [0],
    diagnosticoInicial: [''],
    mecanicoAsignado: [''],
    observaciones: [''],
    estado: ['RECIBIDO'],
    detalles: this.fb.array([]),
  });

  get detalles(): FormArray {
    return this.form.controls.detalles as FormArray;
  }

  ngOnInit(): void {
    this.vehiculoService.listar({ page: 0, size: 200, sort: 'placa,asc' }).subscribe((resp) => {
      this.vehiculosDisponibles.set(resp.content);
    });
    this.cargar();
  }

  cargar(): void {
    this.cargando.set(true);
    this.ordenService
      .listar({
        page: this.page(),
        size: this.size(),
        sort: `${this.sortField()},${this.sortDir()}`,
        search: this.searchTerm() ? `estado:${this.searchTerm()}` : undefined,
      })
      .subscribe({
        next: (resp) => {
          this.ordenes.set(resp.content);
          this.totalElements.set(resp.totalElements);
          this.totalPages.set(resp.totalPages);
          this.cargando.set(false);
        },
        error: () => this.cargando.set(false),
      });
  }

  filtrarPorEstado(estado: string): void {
    this.searchTerm.set(estado);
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

  crearFilaDetalle(descripcion = '', cantidad = 1, precioUnitario = 0) {
    return this.fb.nonNullable.group({
      descripcion: [descripcion, Validators.required],
      cantidad: [cantidad, [Validators.required, Validators.min(1)]],
      precioUnitario: [precioUnitario, [Validators.required, Validators.min(0)]],
    });
  }

  agregarDetalle(): void {
    this.detalles.push(this.crearFilaDetalle());
  }

  quitarDetalle(index: number): void {
    this.detalles.removeAt(index);
  }

  abrirNuevo(): void {
    this.editandoId.set(null);
    this.detalles.clear();
    this.form.reset({ vehiculoId: 0, kilometrajeIngreso: 0, estado: 'RECIBIDO' });
    this.agregarDetalle();
    this.mostrarFormulario.set(true);
  }

  editar(orden: OrdenTrabajo): void {
    this.editandoId.set(orden.id ?? null);
    this.detalles.clear();
    (orden.detalles ?? []).forEach((d) =>
      this.detalles.push(this.crearFilaDetalle(d.descripcion, d.cantidad, d.precioUnitario))
    );
    this.form.patchValue({
      vehiculoId: orden.vehiculoId,
      fechaIngreso: orden.fechaIngreso?.substring(0, 16),
      fechaEntregaEstimada: orden.fechaEntregaEstimada?.substring(0, 16) ?? '',
      kilometrajeIngreso: orden.kilometrajeIngreso ?? 0,
      diagnosticoInicial: orden.diagnosticoInicial ?? '',
      mecanicoAsignado: orden.mecanicoAsignado ?? '',
      observaciones: orden.observaciones ?? '',
      estado: orden.estado ?? 'RECIBIDO',
    });
    this.mostrarFormulario.set(true);
  }

  cancelar(): void {
    this.mostrarFormulario.set(false);
    this.editandoId.set(null);
    this.detalles.clear();
  }

  guardar(): void {
    if (this.form.invalid || this.detalles.length === 0) {
      this.form.markAllAsTouched();
      return;
    }
    const raw = this.form.getRawValue();
    const payload: OrdenTrabajo = {
      vehiculoId: raw.vehiculoId,
      fechaIngreso: raw.fechaIngreso,
      fechaEntregaEstimada: raw.fechaEntregaEstimada || undefined,
      kilometrajeIngreso: raw.kilometrajeIngreso,
      diagnosticoInicial: raw.diagnosticoInicial,
      mecanicoAsignado: raw.mecanicoAsignado,
      observaciones: raw.observaciones,
      estado: raw.estado,
      detalles: raw.detalles,
    };
    const id = this.editandoId();
    const request = id ? this.ordenService.actualizar(id, payload) : this.ordenService.crear(payload);
    request.subscribe(() => {
      this.cancelar();
      this.cargar();
    });
  }

  eliminar(orden: OrdenTrabajo): void {
    if (!orden.id) {
      return;
    }
    if (!confirm(`¿Cancelar la orden ${orden.numeroOrden}?`)) {
      return;
    }
    this.ordenService.eliminar(orden.id).subscribe(() => this.cargar());
  }

  imprimir(orden: OrdenTrabajo): void {
    if (!orden.id) {
      return;
    }
    this.ordenService.obtenerParaImpresion(orden.id).subscribe((data) => {
      this.ordenImpresion.set(data);
      setTimeout(() => window.print(), 100);
    });
  }

  cerrarImpresion(): void {
    this.ordenImpresion.set(null);
  }
}
