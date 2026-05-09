import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';

@Component({ selector: 'app-navbar', templateUrl: './navbar.component.html' })
export class NavbarComponent implements OnInit {
  user$ = this.auth.user$;
  theme: 'light' | 'dark' = 'dark';
  searchTerm = '';

  constructor(public auth: AuthService, private router: Router) {}

  ngOnInit(): void {
    const saved = localStorage.getItem('SabMarket_theme');
    this.theme = saved === 'light' ? 'light' : 'dark';
    this.applyTheme();
  }

  submitSearch(): void {
    const keyword = this.searchTerm.trim();
    this.router.navigate(['/catalog'], { queryParams: keyword ? { q: keyword } : {} });
  }

  toggleTheme(): void {
    this.theme = this.theme === 'dark' ? 'light' : 'dark';
    localStorage.setItem('SabMarket_theme', this.theme);
    this.applyTheme();
  }

  private applyTheme(): void {
    document.body.classList.toggle('light-mode', this.theme === 'light');
  }

  logout(): void {
    this.auth.logout();
    this.router.navigate(['/']);
  }
}
