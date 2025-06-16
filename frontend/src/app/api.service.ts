import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable, of} from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ApiService {
  private baseUrl = 'http://localhost:8080/recipes';

  constructor(private http: HttpClient) {
  }

  search(query: string): Observable<any> {
    return this.http.get<any[]>(`${this.baseUrl}/searchByCuisineName`, {
      params: { query }
    });
  }
}
