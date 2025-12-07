package com.example.userservice.api1;

import com.example.userservice.api.dto.UserProfileRequest;
import com.example.userservice.api.dto.UserProfileResponse;
import com.example.userservice.service.UserProfileService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@CrossOrigin(origins = "*")
public class UserProfileController {

    private final UserProfileService service;

    public UserProfileController(UserProfileService service) {
        this.service = service;
    }

    @GetMapping
    public List<UserProfileResponse> getAllUsers() {
        return service.getAllUsers();
    }

    @PostMapping("/{userId}/profile")
    public UserProfileResponse saveUserProfile(
            @PathVariable Long userId,
            @Valid @RequestBody UserProfileRequest request
    ) {
        return service.createOrUpdate(userId, request);
    }

    @GetMapping("/{userId}/profile")
    public UserProfileResponse getUserProfile(@PathVariable Long userId) {
        return service.getById(userId);
    }
}
