package com.example.nutritionservice.api.dto;

import java.time.LocalDate;

public class NutritionDailySummaryResponse {

    private LocalDate mealDate;
    private Integer totalCalories;
    private Integer totalProteinGrams;
    private Integer totalCarbsGrams;
    private Integer totalFatGrams;

    public LocalDate getMealDate() {
        return mealDate;
    }

    public void setMealDate(LocalDate mealDate) {
        this.mealDate = mealDate;
    }

    public Integer getTotalCalories() {
        return totalCalories;
    }

    public void setTotalCalories(Integer totalCalories) {
        this.totalCalories = totalCalories;
    }

    public Integer getTotalProteinGrams() {
        return totalProteinGrams;
    }

    public void setTotalProteinGrams(Integer totalProteinGrams) {
        this.totalProteinGrams = totalProteinGrams;
    }

    public Integer getTotalCarbsGrams() {
        return totalCarbsGrams;
    }

    public void setTotalCarbsGrams(Integer totalCarbsGrams) {
        this.totalCarbsGrams = totalCarbsGrams;
    }

    public Integer getTotalFatGrams() {
        return totalFatGrams;
    }

    public void setTotalFatGrams(Integer totalFatGrams) {
        this.totalFatGrams = totalFatGrams;
    }
}
