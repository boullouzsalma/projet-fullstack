import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Cart } from '../models';
@Injectable({ providedIn: 'root' })
export class CartService {
  constructor(private http: HttpClient) {}
  getCart(userId: number): Observable<Cart> { return this.http.get<Cart>(`${environment.apiUrl}/cart/${userId}`); }
  addToCart(userId: number, productId: number, quantity: number): Observable<Cart> {
    return this.http.post<Cart>(`${environment.apiUrl}/cart/add`, { userId, productId, quantity });
  }
  updateQuantity(itemId: number, quantity: number): Observable<Cart> {
    return this.http.put<Cart>(`${environment.apiUrl}/cart/update`, { itemId, quantity });
  }
  removeItem(itemId: number): Observable<Cart> { return this.http.delete<Cart>(`${environment.apiUrl}/cart/remove/${itemId}`); }
}
