import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BaseApiService } from './base-api.service';
import { Vehiculo } from '../models/vehiculo.model';

@Injectable({ providedIn: 'root' })
export class VehiculoService extends BaseApiService<Vehiculo> {
  constructor(http: HttpClient) {
    super(http, '/api/v1/vehiculos');
  }
}
