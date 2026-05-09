# SabMarket E-Store - Full Stack Project
SabMarket is a full stack e-commerce project with a premium marketplace interface, dark/light theme switch, product catalog, cart, orders, profiles, admin product management and MongoDB product reviews.

## Stack
Backend:
- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- Spring Data MongoDB
- Spring Security + BCrypt
- MySQL
- Maven

Frontend:
- Angular 17
- TypeScript
- Reactive Forms
- HttpClient
- Responsive CSS
- Dark and light theme support

## Features
- User registration and login.
- Demo accounts reset automatically at backend startup.
- Profile management.
- Realistic catalog with 32 products and 8 categories.
- Search and category filtering.
- Product detail page with reviews.
- Cart add/remove/update quantity.
- Checkout with stock update.
- Order history.
- Product reviews stored in MongoDB.
- Admin product CRUD.
- Custom SabMarket logo and premium store interface.

## Required software
- Java 17+
- Maven
- Node.js 18+
- Angular CLI or npx
- XAMPP / MySQL
- MongoDB Community Server

## Database
Create the MySQL database:

```sql
CREATE DATABASE IF NOT EXISTS estore_db;
```

MongoDB local connection:

```text
mongodb://localhost:27017
```

## Run backend
```bash
cd backend-estore
mvn clean spring-boot:run
```

Backend API:

```text
http://localhost:8080/api
```

Test products:

```text
http://localhost:8080/api/products
```

## Run frontend
```bash
cd frontend-estore
npm install
npx ng serve --host 127.0.0.1 --port 4200
```
Open:

```text
http://127.0.0.1:4200
```

## Demo accounts
Customer:
```text
Email: user@estore.com
Password: user1234
```

Admin:
```text
Email: admin@estore.com
Password: admin123
```

## Suggested demo flow
1. Open the home page.
2. Switch between dark and light mode from the navbar.
3. Login using the customer account.
4. Browse the catalog.
5. Filter by category and search products.
6. Open a product detail page.
7. Add a product review.
8. Add products to cart.
9. Update cart quantity.
10. Checkout.
11. Open order history.
12. Login as admin and manage products.

## Main API endpoints
```text
POST   /api/auth/register
POST   /api/auth/login
GET    /api/categories
GET    /api/products
GET    /api/products/{id}
GET    /api/cart/{userId}
POST   /api/cart/add
PUT    /api/cart/update
DELETE /api/cart/remove/{itemId}
POST   /api/orders?userId={id}
GET    /api/orders/user/{userId}
POST   /api/reviews
GET    /api/reviews/product/{productId}
GET    /api/users/{userId}/profile
PUT    /api/users/{userId}/profile
POST   /api/admin/products
PUT    /api/admin/products/{id}
DELETE /api/admin/products/{id}
```

## Note
Spring Security is simplified for the demo: all API requests are permitted, while passwords are hashed with BCrypt. A production version should add JWT, backend role checks and Angular guards.


## SabMarket clean theme update
This version includes the requested clean UI changes:
- Hidden browser scrollbars while keeping pages scrollable.
- Transparent command-style search bar in the navbar.
- Working navbar search: pressing Enter opens the catalog with the typed keyword.
- Real marketing visuals in the hero and category sections.
- Removed the numbered feature section from the home page.
- Removed the global footer from all pages.
- Redesigned dark/light mode switch.

Run the backend and frontend as usual:

```bash
cd backend-estore
mvn clean spring-boot:run
```

```bash
cd frontend-estore
npm install
npx ng serve --host 127.0.0.1 --port 4200
```