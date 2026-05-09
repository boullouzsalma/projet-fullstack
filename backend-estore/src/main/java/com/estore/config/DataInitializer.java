package com.estore.config;

import com.estore.catalog.entity.Category;
import com.estore.catalog.entity.Product;
import com.estore.catalog.repository.CategoryRepository;
import com.estore.catalog.repository.ProductRepository;
import com.estore.customer.entity.Profile;
import com.estore.customer.entity.User;
import com.estore.customer.repository.UserRepository;
import com.estore.inventory.entity.Inventory;
import com.estore.review.entity.Review;
import com.estore.review.repository.ReviewRepository;
import com.estore.shopping.entity.Cart;
import com.estore.shopping.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final ReviewRepository reviewRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner seedData() {
        return args -> {
            seedUsers();
            seedCatalog();
            seedReviews();
        };
    }

    private void seedUsers() {
        upsertUser(
                "Admin",
                "SabMarket",
                "admin@estore.com",
                "admin123",
                "ADMIN",
                "0600000000",
                "Head office, Casablanca Finance City",
                "Casablanca",
                "Morocco"
        );

        upsertUser(
                "Salma",
                "Client",
                "user@estore.com",
                "user1234",
                "USER",
                "0612345678",
                "Ain Chock, Maarif",
                "Casablanca",
                "Morocco"
        );
    }

    private void upsertUser(String firstName, String lastName, String email, String password, String role,
                            String phone, String address, String city, String country) {
        User user = userRepository.findByEmail(email).orElseGet(User::new);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);

        Profile profile = user.getProfile();
        if (profile == null) {
            profile = Profile.builder().user(user).build();
            user.setProfile(profile);
        }
        profile.setPhone(phone);
        profile.setAddress(address);
        profile.setCity(city);
        profile.setCountry(country);

        User saved = userRepository.save(user);
        cartRepository.findByUserId(saved.getId()).orElseGet(() ->
                cartRepository.save(Cart.builder().createdAt(LocalDateTime.now()).user(saved).build())
        );
    }

    private void seedCatalog() {
        Category smartphones = category("Smartphones", "Latest Android and iPhone devices for everyday life.");
        Category laptops = category("Laptops", "Work, study and gaming computers with modern performance.");
        Category audio = category("Audio", "Headphones, earbuds and speakers for premium sound.");
        Category gaming = category("Gaming", "Consoles, controllers, keyboards and gaming accessories.");
        Category fashion = category("Fashion", "Backpacks, watches and clean daily essentials.");
        Category home = category("Home Office", "Desk setup, lighting and ergonomic accessories.");
        Category beauty = category("Beauty & Care", "Personal care products and grooming devices.");
        Category books = category("Books", "Practical books for programming, business and design.");

        List<ProductSeed> products = List.of(
                new ProductSeed("iPhone 15 Pro 256GB", 13499.0, "Titanium smartphone with A17 Pro chip, excellent camera and premium display.", "https://images.unsplash.com/photo-1695048133142-1a20484d2569?auto=format&fit=crop&w=900&q=80", smartphones, 9),
                new ProductSeed("Samsung Galaxy S24 Ultra", 11990.0, "Flagship Android phone with bright AMOLED display, S Pen and pro camera system.", "https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?auto=format&fit=crop&w=900&q=80", smartphones, 14),
                new ProductSeed("Google Pixel 8 Pro", 8990.0, "AI-focused smartphone with clean Android experience and impressive photography.", "https://images.unsplash.com/photo-1662947995686-ec51666352ec?auto=format&fit=crop&w=900&q=80", smartphones, 11),
                new ProductSeed("Xiaomi Redmi Note 13 Pro", 3490.0, "Fast charging, large display and reliable performance at a friendly price.", "https://images.unsplash.com/photo-1598327105666-5b89351aff97?auto=format&fit=crop&w=900&q=80", smartphones, 28),

                new ProductSeed("MacBook Air M3 13 inch", 13990.0, "Lightweight laptop with Apple silicon, all-day battery life and silent performance.", "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?auto=format&fit=crop&w=900&q=80", laptops, 8),
                new ProductSeed("Dell XPS 15 Creator", 15990.0, "Premium Windows laptop for design, development and productivity.", "https://images.unsplash.com/photo-1593642632823-8f785ba67e45?auto=format&fit=crop&w=900&q=80", laptops, 7),
                new ProductSeed("Lenovo ThinkPad E14", 7790.0, "Professional laptop with comfortable keyboard, solid build and business reliability.", "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?auto=format&fit=crop&w=900&q=80", laptops, 16),
                new ProductSeed("ASUS ROG Strix G16", 16990.0, "Gaming laptop with high refresh display, strong cooling and RTX graphics.", "https://images.unsplash.com/photo-1603302576837-37561b2e2302?auto=format&fit=crop&w=900&q=80", laptops, 5),

                new ProductSeed("Sony WH-1000XM5 Headphones", 3990.0, "Noise cancelling wireless headphones with clear calls and rich sound.", "https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb?auto=format&fit=crop&w=900&q=80", audio, 18),
                new ProductSeed("Apple AirPods Pro 2", 2790.0, "Compact earbuds with active noise cancellation and adaptive transparency.", "https://images.unsplash.com/photo-1606220588913-b3aacb4d2f46?auto=format&fit=crop&w=900&q=80", audio, 23),
                new ProductSeed("JBL Charge 5 Speaker", 1690.0, "Portable waterproof Bluetooth speaker with powerful battery and outdoor sound.", "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?auto=format&fit=crop&w=900&q=80", audio, 20),
                new ProductSeed("Blue Yeti USB Microphone", 1390.0, "Studio-style microphone for streaming, meetings and podcasts.", "https://images.unsplash.com/photo-1590602847861-f357a9332bbc?auto=format&fit=crop&w=900&q=80", audio, 10),

                new ProductSeed("PlayStation 5 Slim", 6490.0, "Next generation console with fast SSD, DualSense controller and 4K gaming.", "https://images.unsplash.com/photo-1606813907291-d86efa9b94db?auto=format&fit=crop&w=900&q=80", gaming, 6),
                new ProductSeed("Xbox Series X", 5990.0, "Powerful console for 4K gaming, Game Pass and fast load times.", "https://images.unsplash.com/photo-1621259182978-fbf93132d53d?auto=format&fit=crop&w=900&q=80", gaming, 7),
                new ProductSeed("Logitech MX Mechanical Keyboard", 1490.0, "Low-profile mechanical keyboard for comfortable coding and office work.", "https://images.unsplash.com/photo-1587829741301-dc798b83add3?auto=format&fit=crop&w=900&q=80", gaming, 22),
                new ProductSeed("Razer Basilisk V3 Mouse", 790.0, "Ergonomic gaming mouse with precise sensor and programmable buttons.", "https://images.unsplash.com/photo-1527814050087-3793815479db?auto=format&fit=crop&w=900&q=80", gaming, 30),

                new ProductSeed("Minimal Urban Backpack", 349.0, "Water-resistant daily backpack with padded laptop pocket and clean style.", "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?auto=format&fit=crop&w=900&q=80", fashion, 35),
                new ProductSeed("Classic Smart Watch", 899.0, "Elegant connected watch for sport, notifications and health tracking.", "https://images.unsplash.com/photo-1523275335684-37898b6baf30?auto=format&fit=crop&w=900&q=80", fashion, 19),
                new ProductSeed("Premium Leather Wallet", 299.0, "Slim genuine leather wallet with RFID protection and modern finish.", "https://images.unsplash.com/photo-1627123424574-724758594e93?auto=format&fit=crop&w=900&q=80", fashion, 40),
                new ProductSeed("Everyday Sneakers", 649.0, "Comfortable sneakers with breathable upper and durable rubber sole.", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?auto=format&fit=crop&w=900&q=80", fashion, 24),

                new ProductSeed("Ergonomic Office Chair", 2190.0, "Adjustable chair with lumbar support for long study and coding sessions.", "https://images.unsplash.com/photo-1580480055273-228ff5388ef8?auto=format&fit=crop&w=900&q=80", home, 12),
                new ProductSeed("Aluminium Laptop Stand", 249.0, "Stable stand that improves posture and cooling during work.", "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?auto=format&fit=crop&w=900&q=80", home, 34),
                new ProductSeed("LED Desk Lamp Pro", 399.0, "Soft adjustable light with touch controls for focused night work.", "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?auto=format&fit=crop&w=900&q=80", home, 26),
                new ProductSeed("Wireless Charging Station", 499.0, "Clean desk charger for phone, earbuds and smart watch.", "https://images.unsplash.com/photo-1618577608401-7f4c7cc3edcd?auto=format&fit=crop&w=900&q=80", home, 17),

                new ProductSeed("Dyson Supersonic Hair Dryer", 4990.0, "Premium hair dryer with intelligent heat control and fast drying.", "https://images.unsplash.com/photo-1522338140262-f46f5913618a?auto=format&fit=crop&w=900&q=80", beauty, 6),
                new ProductSeed("Philips OneBlade Groomer", 690.0, "Hybrid trimmer and shaver for clean lines and easy grooming.", "https://images.unsplash.com/photo-1621607512022-6aecc4fed814?auto=format&fit=crop&w=900&q=80", beauty, 21),
                new ProductSeed("Skincare Routine Set", 540.0, "Hydrating cleanser, serum and moisturizer for daily skin care.", "https://images.unsplash.com/photo-1556228720-195a672e8a03?auto=format&fit=crop&w=900&q=80", beauty, 18),
                new ProductSeed("Electric Toothbrush Pro", 790.0, "Smart toothbrush with pressure sensor, timer and long battery life.", "https://images.unsplash.com/photo-1559591934-3eb1b27e8a2e?auto=format&fit=crop&w=900&q=80", beauty, 15),

                new ProductSeed("Clean Code", 230.0, "Reference book for writing readable, maintainable and professional code.", "https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=900&q=80", books, 30),
                new ProductSeed("System Design Interview", 390.0, "Practical guide for scalable architecture, APIs and databases.", "https://images.unsplash.com/photo-1456513080510-7bf3a84b82f8?auto=format&fit=crop&w=900&q=80", books, 18),
                new ProductSeed("Atomic Habits", 165.0, "Bestselling productivity book about tiny changes and durable routines.", "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?auto=format&fit=crop&w=900&q=80", books, 25),
                new ProductSeed("Design of Everyday Things", 210.0, "Classic design book about usability, product thinking and user experience.", "https://images.unsplash.com/photo-1524995997946-a1c2e315a42f?auto=format&fit=crop&w=900&q=80", books, 20)
        );

        products.forEach(this::upsertProduct);
    }

    private Category category(String name, String description) {
        Category category = categoryRepository.findByNameIgnoreCase(name).orElseGet(Category::new);
        category.setName(name);
        category.setDescription(description);
        return categoryRepository.save(category);
    }

    private void upsertProduct(ProductSeed seed) {
        Product product = productRepository.findByNameIgnoreCase(seed.name()).orElseGet(Product::new);
        product.setName(seed.name());
        product.setPrice(seed.price());
        product.setDescription(seed.description());
        product.setImageUrl(seed.imageUrl());
        product.setCategory(seed.category());

        Inventory inventory = product.getInventory();
        if (inventory == null) {
            inventory = Inventory.builder().product(product).build();
            product.setInventory(inventory);
        }
        inventory.setQuantity(seed.quantity());

        productRepository.save(product);
    }

    private void seedReviews() {
        if (reviewRepository.count() > 0 || productRepository.count() == 0) {
            return;
        }

        Long userId = userRepository.findByEmail("user@estore.com")
                .map(User::getId)
                .orElse(1L);

        productRepository.findAll().stream().limit(8).forEach(product -> {
            reviewRepository.save(Review.builder()
                    .productId(product.getId())
                    .userId(userId)
                    .authorName("Salma Client")
                    .rating(5)
                    .comment("Great quality, fast delivery and a clean shopping experience.")
                    .createdAt(LocalDateTime.now())
                    .build());

            reviewRepository.save(Review.builder()
                    .productId(product.getId())
                    .userId(userId)
                    .authorName("Yassine Buyer")
                    .rating(4)
                    .comment("Product matches the description and feels premium for the price.")
                    .createdAt(LocalDateTime.now().minusDays(2))
                    .build());
        });
    }

    private record ProductSeed(String name, Double price, String description, String imageUrl, Category category, Integer quantity) {}
}
