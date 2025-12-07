package com.example.progressservice.api.dto;

public class ProgressSummaryResponse {

    private Long userId;
    private Double latestWeightKg;
    private Double bmi;
    private Double weightChangeLast7Days;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Double getLatestWeightKg() {
        return latestWeightKg;
    }

    public void setLatestWeightKg(Double latestWeightKg) {
        this.latestWeightKg = latestWeightKg;
    }

    public Double getBmi() {
        return bmi;
    }

    public void setBmi(Double bmi) {
        this.bmi = bmi;
    }

    public Double getWeightChangeLast7Days() {
        return weightChangeLast7Days;
    }

    public void setWeightChangeLast7Days(Double weightChangeLast7Days) {
        this.weightChangeLast7Days = weightChangeLast7Days;
    }


}
