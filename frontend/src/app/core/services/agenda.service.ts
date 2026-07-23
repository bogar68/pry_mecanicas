import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BaseApiService } from './base-api.service';
import { Agenda } from '../models/agenda.model';

@Injectable({ providedIn: 'root' })
export class AgendaService extends BaseApiService<Agenda> {
  constructor(http: HttpClient) {
    super(http, '/api/v1/agenda');
  }
}
