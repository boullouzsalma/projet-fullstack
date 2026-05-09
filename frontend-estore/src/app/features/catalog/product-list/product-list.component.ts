import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Category, Product } from '../../../core/models';
import { CatalogService } from '../../../core/services/catalog.service';
import { CartService } from '../../../core/services/cart.service';
import { AuthService } from '../../../core/services/auth.service';
@Component({ selector: 'app-product-list', templateUrl: './product-list.component.html' })
export class ProductListComponent implements OnInit {
  products: Product[] = [];
  categories: Category[] = [];
  keyword = '';
  selectedCategory?: number;
  message = '';

  constructor(
    private catalog: CatalogService,
    private cart: CartService,
    private auth: AuthService,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.loadCategories();
    this.route.queryParamMap.subscribe(params => {
      this.keyword = params.get('q') || '';
      this.loadProducts();
    });
  }

  loadCategories(): void { this.catalog.getCategories().subscribe(c => this.categories = c); }
  loadProducts(): void { this.catalog.getProducts(this.keyword, this.selectedCategory).subscribe(p => this.products = p); }
  add(product: Product): void {
    const user = this.auth.currentUser;
    if (!user) { this.router.navigate(['/login']); return; }
    this.cart.addToCart(user.userId, product.id, 1).subscribe({
      next: () => this.message = `${product.name} added to cart`,
      error: err => this.message = err.error?.message || 'Unable to add product'
    });
  }
}
