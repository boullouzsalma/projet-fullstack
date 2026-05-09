package com.estore.customer.service;
import com.estore.customer.dto.*;
import com.estore.customer.entity.*;
import com.estore.customer.repository.UserRepository;
import com.estore.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service @RequiredArgsConstructor
public class ProfileService {
    private final UserRepository userRepository;
    public ProfileResponse getProfile(Long userId) { return toResponse(findUser(userId)); }
    @Transactional
    public ProfileResponse updateProfile(Long userId, UpdateProfileRequest request) {
        User user = findUser(userId);
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        Profile p = user.getProfile();
        if (p == null) { p = Profile.builder().user(user).build(); user.setProfile(p); }
        p.setPhone(request.getPhone()); p.setAddress(request.getAddress()); p.setCity(request.getCity()); p.setCountry(request.getCountry());
        return toResponse(userRepository.save(user));
    }
    private User findUser(Long id) { return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found")); }
    private ProfileResponse toResponse(User user) {
        Profile p = user.getProfile();
        return ProfileResponse.builder().userId(user.getId()).firstName(user.getFirstName()).lastName(user.getLastName()).email(user.getEmail())
            .phone(p != null ? p.getPhone() : "").address(p != null ? p.getAddress() : "").city(p != null ? p.getCity() : "").country(p != null ? p.getCountry() : "").build();
    }
}
