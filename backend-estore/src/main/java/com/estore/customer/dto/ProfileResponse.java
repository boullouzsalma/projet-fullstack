package com.estore.customer.dto;
import lombok.Builder; import lombok.Getter;
@Getter @Builder
public class ProfileResponse {
    private Long userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String country;
}
