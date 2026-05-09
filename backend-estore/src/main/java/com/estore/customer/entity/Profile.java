package com.estore.customer.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Profile {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String phone;
    private String address;
    private String city;
    private String country;
    @JsonIgnore @OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id")
    private User user;
}
