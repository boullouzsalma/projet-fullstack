package com.estore.billing.entity;
import com.estore.catalog.entity.Product;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer quantity;
    private Double unitPrice;
    @JsonIgnore @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="order_id")
    private CustomerOrder order;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="product_id")
    private Product product;
}
