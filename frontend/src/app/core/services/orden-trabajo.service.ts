import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BaseApiService } from './base-api.service';
import { OrdenTrabajo } from '../models/orden-trabajo.model';

@Injectable({ providedIn: 'root' })
export class OrdenTrabajoService extends BaseApiService<OrdenTrabajo> {
  constructor(http: HttpClient) {
    super(http, '/api/v1/ordenes-trabajo');
  }

  obtenerParaImpresion(id: number) {
    return this.http.get<OrdenTrabajo>(`${this.baseUrl}/${id}/impresion`);
  }
}
