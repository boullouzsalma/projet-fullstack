import { Component, OnInit } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { Category, Product } from '../../core/models';
import { CatalogService } from '../../core/services/catalog.service';
@Component({ selector: 'app-admin-products', templateUrl: './admin-products.component.html' })
export class AdminProductsComponent implements OnInit {
  products: Product[] = []; categories: Category[] = []; selected?: Product; message = '';
  form = this.fb.group({ name: ['', Validators.required], price: [0, [Validators.required, Validators.min(1)]], description: [''], imageUrl: [''], categoryId: [0, Validators.required], quantity: [0, [Validators.required, Validators.min(0)]] });
  constructor(private fb: FormBuilder, private catalog: CatalogService) {}
  ngOnInit(): void { this.load(); this.catalog.getCategories().subscribe(c => { this.categories = c; if (c.length) this.form.patchValue({categoryId: c[0].id}); }); }
  load(): void { this.catalog.getProducts().subscribe(p => this.products = p); }
  edit(product: Product): void { this.selected = product; this.form.patchValue({ name: product.name, price: product.price, description: product.description, imageUrl: product.imageUrl, categoryId: product.categoryId, quantity: product.stock }); }
  reset(): void { this.selected = undefined; this.form.reset({ name: '', price: 0, description: '', imageUrl: '', categoryId: this.categories[0]?.id || 0, quantity: 0 }); }
  save(): void {
    if (this.form.invalid) return;
    const data = this.form.getRawValue();
    const call = this.selected ? this.catalog.updateProduct(this.selected.id, data) : this.catalog.createProduct(data);
    call.subscribe(() => { this.message = 'Product saved successfully'; this.reset(); this.load(); });
  }
  delete(product: Product): void { this.catalog.deleteProduct(product.id).subscribe(() => { this.message = 'Product deleted'; this.load(); }); }
}
