package com.estore.customer.dto;
import lombok.AllArgsConstructor; import lombok.Getter;
@Getter @AllArgsConstructor
public class AuthResponse {
    private Long userId;
    private String fullName;
    private String email;
    private String role;
}
