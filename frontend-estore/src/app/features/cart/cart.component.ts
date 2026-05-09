import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Cart } from '../../core/models';
import { AuthService } from '../../core/services/auth.service';
import { CartService } from '../../core/services/cart.service';
import { OrderService } from '../../core/services/order.service';
@Component({ selector: 'app-cart', templateUrl: './cart.component.html' })
export class CartComponent implements OnInit {
  cart?: Cart; message = '';
  constructor(private auth: AuthService, private cartService: CartService, private orderService: OrderService, private router: Router) {}
  ngOnInit(): void { this.load(); }
  load(): void { const user = this.auth.currentUser; if (!user) { this.router.navigate(['/login']); return; } this.cartService.getCart(user.userId).subscribe(c => this.cart = c); }
  update(itemId: number, quantity: number): void {
    this.cartService.updateQuantity(itemId, Number(quantity)).subscribe({ next: c => this.cart = c, error: err => this.message = err.error?.message || 'Update failed' });
  }
  remove(itemId: number): void { this.cartService.removeItem(itemId).subscribe(c => this.cart = c); }
  checkout(): void {
    const user = this.auth.currentUser; if (!user) return;
    this.orderService.placeOrder(user.userId).subscribe({ next: () => this.router.navigate(['/orders']), error: err => this.message = err.error?.message || 'Order failed' });
  }
}
