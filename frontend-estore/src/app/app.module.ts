import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { NavbarComponent } from './shared/navbar/navbar.component';
import { ImgFallbackDirective } from './shared/img-fallback.directive';
import { HomeComponent } from './features/home/home.component';
import { LoginComponent } from './features/auth/login/login.component';
import { RegisterComponent } from './features/auth/register/register.component';
import { ProductListComponent } from './features/catalog/product-list/product-list.component';
import { ProductDetailComponent } from './features/catalog/product-detail/product-detail.component';
import { CartComponent } from './features/cart/cart.component';
import { OrdersComponent } from './features/orders/orders.component';
import { ProfileComponent } from './features/profile/profile.component';
import { AdminProductsComponent } from './features/admin/admin-products.component';
@NgModule({
  declarations: [AppComponent, NavbarComponent, HomeComponent, LoginComponent, RegisterComponent, ProductListComponent, ProductDetailComponent, CartComponent, OrdersComponent, ProfileComponent, AdminProductsComponent, ImgFallbackDirective],
  imports: [BrowserModule, HttpClientModule, FormsModule, ReactiveFormsModule, RouterModule, AppRoutingModule],
  bootstrap: [AppComponent]
})
export class AppModule {}
