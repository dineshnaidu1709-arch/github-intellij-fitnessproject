package com.example.nutritionservice.api.dto;

import com.example.nutritionservice.domain.MealType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class NutritionEntryCreateRequest {

    @NotNull
    private Long userId;

    private LocalDate entryDate;

    @NotNull
    private MealType mealType;

    @Positive
    private Integer calories;

    private Double proteinGrams;
    private Double carbsGrams;
    private Double fatGrams;
    private String notes;

    // getters and setters...

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public LocalDate getEntryDate() { return entryDate; }
    public void setEntryDate(LocalDate entryDate) { this.entryDate = entryDate; }

    public MealType getMealType() { return mealType; }
    public void setMealType(MealType mealType) { this.mealType = mealType; }

    public Integer getCalories() { return calories; }
    public void setCalories(Integer calories) { this.calories = calories; }

    public Double getProteinGrams() { return proteinGrams; }
    public void setProteinGrams(Double proteinGrams) { this.proteinGrams = proteinGrams; }

    public Double getCarbsGrams() { return carbsGrams; }
    public void setCarbsGrams(Double carbsGrams) { this.carbsGrams = carbsGrams; }

    public Double getFatGrams() { return fatGrams; }
    public void setFatGrams(Double fatGrams) { this.fatGrams = fatGrams; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
