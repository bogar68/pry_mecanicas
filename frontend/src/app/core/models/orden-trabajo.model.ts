export interface OrdenTrabajoDetalle {
  id?: number;
  descripcion: string;
  cantidad: number;
  precioUnitario: number;
  subtotal?: number;
}

export interface OrdenTrabajo {
  id?: number;
  numeroOrden?: string;
  vehiculoId: number;
  vehiculoPlaca?: string;
  clienteNombreCompleto?: string;
  fechaIngreso: string;
  fechaEntregaEstimada?: string;
  fechaEntregaReal?: string;
  kilometrajeIngreso?: number;
  diagnosticoInicial?: string;
  mecanicoAsignado?: string;
  observaciones?: string;
  total?: number;
  estado?: string;
  detalles: OrdenTrabajoDetalle[];
}
