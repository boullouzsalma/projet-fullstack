import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Order } from '../models';
@Injectable({ providedIn: 'root' })
export class OrderService {
  constructor(private http: HttpClient) {}
  placeOrder(userId: number): Observable<Order> {
    const params = new HttpParams().set('userId', userId);
    return this.http.post<Order>(`${environment.apiUrl}/orders`, {}, { params });
  }
  getOrders(userId: number): Observable<Order[]> { return this.http.get<Order[]>(`${environment.apiUrl}/orders/user/${userId}`); }
}
