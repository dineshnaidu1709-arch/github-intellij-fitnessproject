package com.example.userservice.api.dto;

import com.example.userservice.domain.UserActivityLevel;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserProfileRequest {

    @NotBlank
    private String displayName;

    @NotNull @Min(1)
    private Integer age;

    @NotNull @Min(50)
    private Double heightCm;

    @NotNull @Min(10)
    private Double currentWeightKg;

    @NotNull @Min(10)
    private Double targetWeightKg;

    @NotNull
    private UserActivityLevel activityLevel;

    private String preferredUnitSystem = "METRIC";
    private String timeZoneId = "UTC";

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Double getHeightCm() {
        return heightCm;
    }

    public void setHeightCm(Double heightCm) {
        this.heightCm = heightCm;
    }

    public Double getCurrentWeightKg() {
        return currentWeightKg;
    }

    public void setCurrentWeightKg(Double currentWeightKg) {
        this.currentWeightKg = currentWeightKg;
    }

    public Double getTargetWeightKg() {
        return targetWeightKg;
    }

    public void setTargetWeightKg(Double targetWeightKg) {
        this.targetWeightKg = targetWeightKg;
    }

    public UserActivityLevel getActivityLevel() {
        return activityLevel;
    }

    public void setActivityLevel(UserActivityLevel activityLevel) {
        this.activityLevel = activityLevel;
    }

    public String getPreferredUnitSystem() {
        return preferredUnitSystem;
    }

    public void setPreferredUnitSystem(String preferredUnitSystem) {
        this.preferredUnitSystem = preferredUnitSystem;
    }

    public String getTimeZoneId() {
        return timeZoneId;
    }

    public void setTimeZoneId(String timeZoneId) {
        this.timeZoneId = timeZoneId;
    }


    }

