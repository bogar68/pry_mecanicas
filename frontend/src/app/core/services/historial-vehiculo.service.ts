import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BaseApiService } from './base-api.service';
import { HistorialVehiculo } from '../models/historial-vehiculo.model';

@Injectable({ providedIn: 'root' })
export class HistorialVehiculoService extends BaseApiService<HistorialVehiculo> {
  constructor(http: HttpClient) {
    super(http, '/api/v1/historial-vehiculos');
  }
}
