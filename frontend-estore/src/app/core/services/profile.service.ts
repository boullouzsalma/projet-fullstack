import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Profile } from '../models';
@Injectable({ providedIn: 'root' })
export class ProfileService {
  constructor(private http: HttpClient) {}
  getProfile(userId: number): Observable<Profile> { return this.http.get<Profile>(`${environment.apiUrl}/users/${userId}/profile`); }
  updateProfile(userId: number, data: any): Observable<Profile> { return this.http.put<Profile>(`${environment.apiUrl}/users/${userId}/profile`, data); }
}
