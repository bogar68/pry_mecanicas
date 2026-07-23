import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BaseApiService } from './base-api.service';
import { Cliente } from '../models/cliente.model';

@Injectable({ providedIn: 'root' })
export class ClienteService extends BaseApiService<Cliente> {
  constructor(http: HttpClient) {
    super(http, '/api/v1/clientes');
  }
}
