package com.estore.customer.controller;
import com.estore.customer.dto.*;
import com.estore.customer.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/users") @RequiredArgsConstructor
public class ProfileController {
    private final ProfileService profileService;
    @GetMapping("/{userId}/profile")
    public ProfileResponse getProfile(@PathVariable Long userId) { return profileService.getProfile(userId); }
    @PutMapping("/{userId}/profile")
    public ProfileResponse updateProfile(@PathVariable Long userId, @RequestBody UpdateProfileRequest request) { return profileService.updateProfile(userId, request); }
}
