export interface HistorialVehiculo {
  id?: number;
  vehiculoId: number;
  vehiculoPlaca?: string;
  fechaServicio: string;
  tipoServicio: string;
  descripcion?: string;
  kilometraje?: number;
  costo?: number;
  mecanicoResponsable?: string;
  estado?: string;
}
