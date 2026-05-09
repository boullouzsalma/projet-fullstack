package com.estore.customer.entity;
import com.estore.billing.entity.CustomerOrder;
import com.estore.shopping.entity.Cart;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;
@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false) private String firstName;
    @Column(nullable=false) private String lastName;
    @Column(nullable=false, unique=true) private String email;
    @JsonIgnore @Column(nullable=false) private String password;
    @Column(nullable=false) private String role;
    @OneToOne(mappedBy="user", cascade=CascadeType.ALL, orphanRemoval=true)
    private Profile profile;
    @JsonIgnore @OneToOne(mappedBy="user", cascade=CascadeType.ALL, orphanRemoval=true)
    private Cart cart;
    @JsonIgnore @OneToMany(mappedBy="user")
    @Builder.Default private List<CustomerOrder> orders = new ArrayList<>();
}
