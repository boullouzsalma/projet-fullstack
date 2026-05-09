import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { environment } from '../../../environments/environment';
import { AuthResponse } from '../models';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly storageKey = 'SabMarket_user';
  private userSubject = new BehaviorSubject<AuthResponse | null>(this.getStoredUser());
  user$ = this.userSubject.asObservable();

  constructor(private http: HttpClient) {}

  login(data: { email: string; password: string }): Observable<AuthResponse> {
    const payload = { email: data.email.trim().toLowerCase(), password: data.password };
    return this.http.post<AuthResponse>(`${environment.apiUrl}/auth/login`, payload).pipe(tap(user => this.saveUser(user)));
  }

  register(data: { firstName: string; lastName: string; email: string; password: string }): Observable<AuthResponse> {
    const payload = {
      firstName: data.firstName.trim(),
      lastName: data.lastName.trim(),
      email: data.email.trim().toLowerCase(),
      password: data.password
    };
    return this.http.post<AuthResponse>(`${environment.apiUrl}/auth/register`, payload).pipe(tap(user => this.saveUser(user)));
  }

  logout(): void {
    localStorage.removeItem(this.storageKey);
    this.userSubject.next(null);
  }

  get currentUser(): AuthResponse | null { return this.userSubject.value; }
  isLoggedIn(): boolean { return !!this.currentUser; }
  isAdmin(): boolean { return this.currentUser?.role === 'ADMIN'; }

  private saveUser(user: AuthResponse): void {
    localStorage.setItem(this.storageKey, JSON.stringify(user));
    this.userSubject.next(user);
  }

  private getStoredUser(): AuthResponse | null {
    const raw = localStorage.getItem(this.storageKey);
    if (!raw) return null;
    try { return JSON.parse(raw); } catch { localStorage.removeItem(this.storageKey); return null; }
  }
}
