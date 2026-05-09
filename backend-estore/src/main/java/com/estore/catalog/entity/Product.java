package com.estore.catalog.entity;
import com.estore.inventory.entity.Inventory;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false) private String name;
    @Column(nullable=false) private Double price;
    @Column(length=1500) private String description;
    @Column(length=600) private String imageUrl;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="category_id")
    private Category category;
    @OneToOne(mappedBy="product", cascade=CascadeType.ALL, orphanRemoval=true)
    private Inventory inventory;
}
