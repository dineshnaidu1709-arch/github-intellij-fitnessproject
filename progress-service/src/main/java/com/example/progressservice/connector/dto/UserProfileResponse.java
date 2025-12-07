package com.example.progressservice.connector.dto;

public class UserProfileResponse {

    private Long id;
    private String displayName;
    private Integer age;
    private Double heightCm;
    private Double currentWeightKg;
    private Double targetWeightKg;
    private String activityLevel;
    private String preferredUnitSystem;
    private String timeZoneId;

    public Long getId() {
        return id; }
    public void setId(Long id) {
        this.id = id; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public Double getHeightCm() { return heightCm; }
    public void setHeightCm(Double heightCm) { this.heightCm = heightCm; }

    public Double getCurrentWeightKg() { return currentWeightKg; }
    public void setCurrentWeightKg(Double currentWeightKg) { this.currentWeightKg = currentWeightKg; }

    public Double getTargetWeightKg() { return targetWeightKg; }
    public void setTargetWeightKg(Double targetWeightKg) { this.targetWeightKg = targetWeightKg; }

    public String getActivityLevel() { return activityLevel; }
    public void setActivityLevel(String activityLevel) { this.activityLevel = activityLevel; }

    public String getPreferredUnitSystem() { return preferredUnitSystem; }
    public void setPreferredUnitSystem(String preferredUnitSystem) { this.preferredUnitSystem = preferredUnitSystem; }

    public String getTimeZoneId() { return timeZoneId; }
    public void setTimeZoneId(String timeZoneId) { this.timeZoneId = timeZoneId; }
}
