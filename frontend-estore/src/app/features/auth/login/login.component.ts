import { Component } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';

@Component({ selector: 'app-login', templateUrl: './login.component.html' })
export class LoginComponent {
  error = '';
  loading = false;
  form = this.fb.group({
    email: ['user@estore.com', [Validators.required, Validators.email]],
    password: ['user1234', Validators.required]
  });

  constructor(private fb: FormBuilder, private auth: AuthService, private router: Router) {}

  fillDemo(type: 'user' | 'admin'): void {
    this.error = '';
    this.form.setValue(type === 'admin'
      ? { email: 'admin@estore.com', password: 'admin123' }
      : { email: 'user@estore.com', password: 'user1234' }
    );
  }

  submit(): void {
    if (this.form.invalid) return;
    this.loading = true;
    this.error = '';
    const value = this.form.getRawValue();
    this.auth.login({ email: value.email || '', password: value.password || '' }).subscribe({
      next: () => this.router.navigate(['/catalog']),
      error: err => {
        this.error = err.error?.message || 'Login failed. Check backend, database and CORS configuration.';
        this.loading = false;
      }
    });
  }
}
