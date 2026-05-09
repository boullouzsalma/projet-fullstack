package com.estore.catalog.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Category {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, unique=true) private String name;
    @Column(length=600) private String description;
    @JsonIgnore @OneToMany(mappedBy="category")
    @Builder.Default private List<Product> products = new ArrayList<>();
}
