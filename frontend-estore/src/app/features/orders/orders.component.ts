import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Order } from '../../core/models';
import { AuthService } from '../../core/services/auth.service';
import { OrderService } from '../../core/services/order.service';

@Component({ selector: 'app-orders', templateUrl: './orders.component.html' })
export class OrdersComponent implements OnInit {
  orders: Order[] = [];
  message = '';

  constructor(
    private auth: AuthService,
    private orderService: OrderService,
    private router: Router
  ) {}

  ngOnInit(): void {
    const user = this.auth.currentUser;

    if (!user) {
      this.router.navigate(['/login']);
      return;
    }

    this.orderService.getOrders(user.userId).subscribe({
      next: orders => this.orders = orders,
      error: err => this.message = err.error?.message || 'Impossible de charger les commandes'
    });
  }
}