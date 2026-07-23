import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { PageResponse, QueryParams } from '../models/page-response.model';

export abstract class BaseApiService<T> {
  protected constructor(protected readonly http: HttpClient, protected readonly baseUrl: string) {}

  crear(payload: T): Observable<T> {
    return this.http.post<T>(this.baseUrl, payload);
  }

  actualizar(id: number, payload: T): Observable<T> {
    return this.http.put<T>(`${this.baseUrl}/${id}`, payload);
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }

  obtenerPorId(id: number): Observable<T> {
    return this.http.get<T>(`${this.baseUrl}/${id}`);
  }

  listar(query: QueryParams): Observable<PageResponse<T>> {
    let params = new HttpParams().set('page', query.page).set('size', query.size).set('sort', query.sort);
    if (query.search) {
      params = params.set('search', query.search);
    }
    return this.http.get<PageResponse<T>>(this.baseUrl, { params });
  }
}
