import { Component, OnInit, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AgendaService } from '../../../core/services/agenda.service';
import { ClienteService } from '../../../core/services/cliente.service';
import { VehiculoService } from '../../../core/services/vehiculo.service';
import { Agenda } from '../../../core/models/agenda.model';
import { Cliente } from '../../../core/models/cliente.model';
import { Vehiculo } from '../../../core/models/vehiculo.model';

@Component({
  selector: 'app-agenda',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './agenda.component.html',
  styleUrl: '../recepcion-shared.scss',
})
export class AgendaComponent implements OnInit {
  private readonly agendaService = inject(AgendaService);
  private readonly clienteService = inject(ClienteService);
  private readonly vehiculoService = inject(VehiculoService);
  private readonly fb = inject(FormBuilder);

  citas = signal<Agenda[]>([]);
  clientesDisponibles = signal<Cliente[]>([]);
  vehiculosDisponibles = signal<Vehiculo[]>([]);
  totalElements = signal(0);
  totalPages = signal(0);
  page = signal(0);
  size = signal(10);
  sortField = signal('fechaCita');
  sortDir = signal<'asc' | 'desc'>('asc');
  searchTerm = signal('');
  mostrarFormulario = signal(false);
  editandoId = signal<number | null>(null);
  cargando = signal(false);

  form = this.fb.nonNullable.group({
    clienteId: [0, [Validators.required, Validators.min(1)]],
    vehiculoId: [0, [Validators.required, Validators.min(1)]],
    fechaCita: ['', Validators.required],
    horaCita: ['', Validators.required],
    motivo: ['', [Validators.required, Validators.maxLength(200)]],
    observaciones: [''],
    estado: ['PENDIENTE'],
  });

  ngOnInit(): void {
    this.clienteService.listar({ page: 0, size: 200, sort: 'nombres,asc' }).subscribe((resp) => {
      this.clientesDisponibles.set(resp.content);
    });
    this.vehiculoService.listar({ page: 0, size: 200, sort: 'placa,asc' }).subscribe((resp) => {
      this.vehiculosDisponibles.set(resp.content);
    });
    this.cargar();
  }

  cargar(): void {
    this.cargando.set(true);
    this.agendaService
      .listar({
        page: this.page(),
        size: this.size(),
        sort: `${this.sortField()},${this.sortDir()}`,
        search: this.searchTerm() ? `motivo~${this.searchTerm()}` : undefined,
      })
      .subscribe({
        next: (resp) => {
          this.citas.set(resp.content);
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
    this.form.reset({ clienteId: 0, vehiculoId: 0, estado: 'PENDIENTE' });
    this.mostrarFormulario.set(true);
  }

  editar(cita: Agenda): void {
    this.editandoId.set(cita.id ?? null);
    this.form.patchValue({
      clienteId: cita.clienteId,
      vehiculoId: cita.vehiculoId,
      fechaCita: cita.fechaCita,
      horaCita: cita.horaCita,
      motivo: cita.motivo,
      observaciones: cita.observaciones ?? '',
      estado: cita.estado ?? 'PENDIENTE',
    });
    this.mostrarFormulario.set(true);
  }

  cancelar(): void {
    this.mostrarFormulario.set(false);
    this.editandoId.set(null);
    this.form.reset({ clienteId: 0, vehiculoId: 0, estado: 'PENDIENTE' });
  }

  guardar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    const payload = this.form.getRawValue() as Agenda;
    const id = this.editandoId();
    const request = id ? this.agendaService.actualizar(id, payload) : this.agendaService.crear(payload);
    request.subscribe(() => {
      this.cancelar();
      this.cargar();
    });
  }

  eliminar(cita: Agenda): void {
    if (!cita.id) {
      return;
    }
    if (!confirm(`¿Cancelar la cita de ${cita.fechaCita}?`)) {
      return;
    }
    this.agendaService.eliminar(cita.id).subscribe(() => this.cargar());
  }
}
