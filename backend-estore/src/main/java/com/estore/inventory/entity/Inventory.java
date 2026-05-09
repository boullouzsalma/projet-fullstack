package com.estore.inventory.entity;
import com.estore.catalog.entity.Product;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Inventory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false) private Integer quantity;
    @JsonIgnore @OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="product_id")
    private Product product;
}
