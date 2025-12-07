package com.example.userservice.service;

import com.example.userservice.api.dto.UserProfileRequest;
import com.example.userservice.api.dto.UserProfileResponse;
import com.example.userservice.domain.UserProfile;
import com.example.userservice.repository.UserProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class UserProfileService {

    private final UserProfileRepository repository;

    public UserProfileService(UserProfileRepository repository) {
        this.repository = repository;
    }

    public UserProfileResponse createOrUpdate(Long id, UserProfileRequest request) {
        UserProfile profile = (id == null)
                ? new UserProfile()
                : repository.findById(id).orElse(new UserProfile());



        profile.setDisplayName(request.getDisplayName());
        profile.setAge(request.getAge());
        profile.setHeightCm(request.getHeightCm());
        profile.setCurrentWeightKg(request.getCurrentWeightKg());
        profile.setTargetWeightKg(request.getTargetWeightKg());
        profile.setActivityLevel(request.getActivityLevel());
        profile.setPreferredUnitSystem(request.getPreferredUnitSystem());
        profile.setTimeZoneId(request.getTimeZoneId());

        UserProfile saved = repository.save(profile);
        return mapToResponse(saved);
    }

    public UserProfileResponse getById(Long id) {
        UserProfile profile = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("UserProfile not found: " + id));
        return mapToResponse(profile);
    }

    public List<UserProfileResponse> getAllUsers() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList(); // works fine with Java 16+
    }

    private UserProfileResponse mapToResponse(UserProfile profile) {
        UserProfileResponse dto = new UserProfileResponse();
        dto.setId(profile.getId());
        dto.setDisplayName(profile.getDisplayName());
        dto.setAge(profile.getAge());
        dto.setHeightCm(profile.getHeightCm());
        dto.setCurrentWeightKg(profile.getCurrentWeightKg());
        dto.setTargetWeightKg(profile.getTargetWeightKg());
        dto.setActivityLevel(profile.getActivityLevel());
        dto.setPreferredUnitSystem(profile.getPreferredUnitSystem());
        dto.setTimeZoneId(profile.getTimeZoneId());
        return dto;
    }
}