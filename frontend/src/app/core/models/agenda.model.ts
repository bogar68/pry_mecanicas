export interface Agenda {
  id?: number;
  clienteId: number;
  clienteNombreCompleto?: string;
  vehiculoId: number;
  vehiculoPlaca?: string;
  fechaCita: string;
  horaCita: string;
  motivo: string;
  observaciones?: string;
  estado?: string;
}
