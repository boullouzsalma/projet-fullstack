package com.estore.customer.service;

import com.estore.customer.dto.AuthResponse;
import com.estore.customer.dto.LoginRequest;
import com.estore.customer.dto.RegisterRequest;
import com.estore.customer.entity.Profile;
import com.estore.customer.entity.User;
import com.estore.customer.repository.UserRepository;
import com.estore.shared.exception.BusinessException;
import com.estore.shopping.entity.Cart;
import com.estore.shopping.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = normalizeEmail(request.getEmail());
        if (userRepository.existsByEmail(email)) {
            throw new BusinessException("This email is already registered. Try login instead.");
        }

        User user = User.builder()
                .firstName(clean(request.getFirstName()))
                .lastName(clean(request.getLastName()))
                .email(email)
                .password(passwordEncoder.encode(request.getPassword()))
                .role("USER")
                .build();

        Profile profile = Profile.builder()
                .phone("")
                .address("")
                .city("")
                .country("Morocco")
                .user(user)
                .build();
        user.setProfile(profile);

        User saved = userRepository.save(user);
        cartRepository.save(Cart.builder().createdAt(LocalDateTime.now()).user(saved).build());

        return toAuth(saved);
    }

    public AuthResponse login(LoginRequest request) {
        String email = normalizeEmail(request.getEmail());
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("Email or password is incorrect"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException("Email or password is incorrect");
        }

        return toAuth(user);
    }

    private AuthResponse toAuth(User user) {
        return new AuthResponse(user.getId(), user.getFirstName() + " " + user.getLastName(), user.getEmail(), user.getRole());
    }

    private String normalizeEmail(String email) {
        return email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
