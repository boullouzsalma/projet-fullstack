import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Review } from '../models';
@Injectable({ providedIn: 'root' })
export class ReviewService {
  constructor(private http: HttpClient) {}
  getProductReviews(productId: number): Observable<Review[]> { return this.http.get<Review[]>(`${environment.apiUrl}/reviews/product/${productId}`); }
  createReview(data: {productId:number; userId:number; authorName:string; rating:number; comment:string}): Observable<Review> {
    return this.http.post<Review>(`${environment.apiUrl}/reviews`, data);
  }
}
