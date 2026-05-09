import { Component, OnInit } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';
import { ProfileService } from '../../core/services/profile.service';
@Component({ selector: 'app-profile', templateUrl: './profile.component.html' })
export class ProfileComponent implements OnInit {
  message = '';
  form = this.fb.group({ firstName: ['', Validators.required], lastName: ['', Validators.required], phone: [''], address: [''], city: [''], country: [''] });
  constructor(private fb: FormBuilder, private auth: AuthService, private profileService: ProfileService, private router: Router) {}
  ngOnInit(): void {
    const user = this.auth.currentUser;
    if (!user) { this.router.navigate(['/login']); return; }
    this.profileService.getProfile(user.userId).subscribe(p => this.form.patchValue(p));
  }
  save(): void {
    const user = this.auth.currentUser;
    if (!user || this.form.invalid) return;
    this.profileService.updateProfile(user.userId, this.form.getRawValue()).subscribe(() => this.message = 'Profile updated successfully');
  }
}
