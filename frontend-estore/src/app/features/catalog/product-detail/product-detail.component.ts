import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';
import { Product, Review } from '../../../core/models';
import { CatalogService } from '../../../core/services/catalog.service';
import { CartService } from '../../../core/services/cart.service';
import { AuthService } from '../../../core/services/auth.service';
import { ReviewService } from '../../../core/services/review.service';
@Component({ selector: 'app-product-detail', templateUrl: './product-detail.component.html' })
export class ProductDetailComponent implements OnInit {
  product?: Product; reviews: Review[] = []; quantity = 1; message = '';
  reviewForm = this.fb.group({ rating: [5, [Validators.required, Validators.min(1), Validators.max(5)]], comment: ['', Validators.required] });
  constructor(private route: ActivatedRoute, private router: Router, private catalog: CatalogService, private cart: CartService, public auth: AuthService, private reviewsService: ReviewService, private fb: FormBuilder) {}
  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.catalog.getProduct(id).subscribe(p => this.product = p);
    this.loadReviews(id);
  }
  loadReviews(productId: number): void { this.reviewsService.getProductReviews(productId).subscribe(r => this.reviews = r); }
  addToCart(): void {
    const user = this.auth.currentUser;
    if (!user) { this.router.navigate(['/login']); return; }
    if (!this.product) return;
    this.cart.addToCart(user.userId, this.product.id, this.quantity).subscribe({
      next: () => this.message = 'Product added to cart successfully',
      error: err => this.message = err.error?.message || 'Unable to add product'
    });
  }
  submitReview(): void {
    const user = this.auth.currentUser;
    if (!user || !this.product || this.reviewForm.invalid) return;
    const v = this.reviewForm.getRawValue();
    this.reviewsService.createReview({ productId: this.product.id, userId: user.userId, authorName: user.fullName, rating: Number(v.rating), comment: v.comment || '' }).subscribe(() => {
      this.reviewForm.patchValue({ rating: 5, comment: '' });
      this.loadReviews(this.product!.id);
    });
  }
}
