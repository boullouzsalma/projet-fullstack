package com.estore.shopping.entity;
import com.estore.catalog.entity.Product;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CartItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false) private Integer quantity;
    @Column(nullable=false) private Double unitPrice;
    @JsonIgnore @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="cart_id")
    private Cart cart;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="product_id")
    private Product product;
}
