export interface AuthResponse { userId: number; fullName: string; email: string; role: string; }
export interface Category { id: number; name: string; description: string; }
export interface Product { id: number; name: string; price: number; description: string; imageUrl: string; categoryId: number; categoryName: string; stock: number; }
export interface CartItem { id: number; productId: number; productName: string; imageUrl: string; quantity: number; unitPrice: number; subtotal: number; availableStock: number; }
export interface Cart { id: number; userId: number; items: CartItem[]; total: number; }
export interface OrderItem { productId: number; productName: string; imageUrl: string; quantity: number; unitPrice: number; subtotal: number; }
export interface Order { id: number; userId: number; orderDate: string; totalAmount: number; status: string; items: OrderItem[]; }
export interface Review { id: string; productId: number; userId: number; authorName: string; rating: number; comment: string; createdAt: string; }
export interface Profile { userId: number; firstName: string; lastName: string; email: string; phone: string; address: string; city: string; country: string; }
