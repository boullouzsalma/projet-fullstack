import { Component } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';

@Component({ selector: 'app-register', templateUrl: './register.component.html' })
export class RegisterComponent {
  error = '';
  loading = false;
  form = this.fb.group({
    firstName: ['', Validators.required],
    lastName: ['', Validators.required],
    email: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required, Validators.minLength(4)]]
  });

  constructor(private fb: FormBuilder, private auth: AuthService, private router: Router) {}

  submit(): void {
    if (this.form.invalid) return;
    this.loading = true;
    this.error = '';
    const value = this.form.getRawValue();
    this.auth.register({
      firstName: value.firstName || '',
      lastName: value.lastName || '',
      email: value.email || '',
      password: value.password || ''
    }).subscribe({
      next: () => this.router.navigate(['/catalog']),
      error: err => {
        this.error = err.error?.message || 'Registration failed. Try another email or check backend.';
        this.loading = false;
      }
    });
  }
}
