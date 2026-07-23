export interface Vehiculo {
  id?: number;
  placa: string;
  marca: string;
  modelo: string;
  anio?: number;
  color?: string;
  tipoVehiculo?: string;
  kilometrajeActual?: number;
  clienteId: number;
  clienteNombreCompleto?: string;
  estado?: string;
}
