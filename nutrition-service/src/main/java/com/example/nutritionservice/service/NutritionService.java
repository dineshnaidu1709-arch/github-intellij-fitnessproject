package com.example.nutritionservice.service;

import com.example.nutritionservice.api.dto.NutritionDailySummaryResponse;
import com.example.nutritionservice.api.dto.NutritionEntryCreateRequest;
import com.example.nutritionservice.domain.NutritionEntry;
import com.example.nutritionservice.repository.NutritionEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class NutritionService {

    private final NutritionEntryRepository repository;

    public NutritionService(NutritionEntryRepository repository) {
        this.repository = repository;
    }

    public NutritionEntry createEntry(NutritionEntryCreateRequest request) {
        NutritionEntry entry = new NutritionEntry();
        entry.setUserId(request.getUserId());
        entry.setEntryDate(request.getEntryDate()); // LocalDate from request
        entry.setMealType(request.getMealType());
        entry.setCalories(request.getCalories());
        entry.setProteinGrams(request.getProteinGrams());
        entry.setCarbsGrams(request.getCarbsGrams());
        entry.setFatGrams(request.getFatGrams());
        entry.setNotes(request.getNotes());
        return repository.save(entry);
    }

    public List<NutritionEntry> getDailyEntries(Long userId, LocalDate date) {
        return repository.findByUserIdAndEntryDate(userId, date);
    }

    public NutritionDailySummaryResponse getDailySummary(Long userId, LocalDate date) {
        List<NutritionEntry> entries = repository.findByUserIdAndEntryDate(userId, date);

        int totalCalories = 0;
        int totalProtein = 0;
        int totalCarbs = 0;
        int totalFat = 0;

        for (NutritionEntry e : entries) {
            totalCalories += (e.getCalories() != null ? e.getCalories() : 0);
            totalProtein  += (e.getProteinGrams() != null ? e.getProteinGrams() : 0);
            totalCarbs    += (e.getCarbsGrams() != null ? e.getCarbsGrams() : 0);
            totalFat      += (e.getFatGrams() != null ? e.getFatGrams() : 0);
        }

        NutritionDailySummaryResponse resp = new NutritionDailySummaryResponse();
        resp.setMealDate(date);
        resp.setTotalCalories(totalCalories);
        resp.setTotalProteinGrams(totalProtein);
        resp.setTotalCarbsGrams(totalCarbs);
        resp.setTotalFatGrams(totalFat);

        return resp;
    }
}
