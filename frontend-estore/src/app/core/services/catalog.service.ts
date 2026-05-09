import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Category, Product } from '../models';
@Injectable({ providedIn: 'root' })
export class CatalogService {
  constructor(private http: HttpClient) {}
  getProducts(keyword = '', categoryId?: number): Observable<Product[]> {
    let params = new HttpParams();
    if (keyword.trim()) params = params.set('keyword', keyword.trim());
    if (categoryId) params = params.set('categoryId', categoryId);
    return this.http.get<Product[]>(`${environment.apiUrl}/products`, { params });
  }
  getProduct(id: number): Observable<Product> { return this.http.get<Product>(`${environment.apiUrl}/products/${id}`); }
  getCategories(): Observable<Category[]> { return this.http.get<Category[]>(`${environment.apiUrl}/categories`); }
  createProduct(data: any): Observable<Product> { return this.http.post<Product>(`${environment.apiUrl}/admin/products`, data); }
  updateProduct(id: number, data: any): Observable<Product> { return this.http.put<Product>(`${environment.apiUrl}/admin/products/${id}`, data); }
  deleteProduct(id: number): Observable<void> { return this.http.delete<void>(`${environment.apiUrl}/admin/products/${id}`); }
}
