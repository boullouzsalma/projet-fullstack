package com.estore.shopping.entity;
import com.estore.customer.entity.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.*;
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Cart {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime createdAt;
    @JsonIgnore @OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id")
    private User user;
    @OneToMany(mappedBy="cart", cascade=CascadeType.ALL, orphanRemoval=true)
    @Builder.Default private List<CartItem> items = new ArrayList<>();
}
