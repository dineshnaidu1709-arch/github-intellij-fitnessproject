package com.example.progressservice.service;

import com.example.progressservice.api.dto.ProgressSummaryResponse;
import com.example.progressservice.api.dto.WeightEntryCreateRequest;
import com.example.progressservice.connector.UserProfileClient;
import com.example.progressservice.domain.WeightEntry;
import com.example.progressservice.repository.WeightEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional
public class ProgressService {

    private final WeightEntryRepository repository;
    private final UserProfileClient userProfileClient;

    public ProgressService(WeightEntryRepository repository,
                           UserProfileClient userProfileClient) {
        this.repository = repository;
        this.userProfileClient = userProfileClient;
    }

    // ✅ 1) Add weight entry (now with optional entryDate from request)
    public WeightEntry addWeightEntry(WeightEntryCreateRequest request) {
        WeightEntry entry = new WeightEntry();
        entry.setUserId(request.getUserId());
        entry.setEntryDate(
                request.getEntryDate() != null ? request.getEntryDate() : LocalDate.now()
        );
        entry.setWeightKg(request.getWeightKg());
        return repository.save(entry);
    }

    // ✅ 2) Get progress summary
    public ProgressSummaryResponse getSummary(Long userId) {
        // 1) Get all entries for user, oldest → newest
        List<WeightEntry> allEntries = repository.findByUserIdOrderByEntryDateAsc(userId);

        ProgressSummaryResponse response = new ProgressSummaryResponse();
        response.setUserId(userId);

        // 2) If no entries, just return empty summary (no error)
        if (allEntries.isEmpty()) {
            // latestWeightKg, bmi, weightChangeLast7Days stay null
            return response;
        }

        // 3) Latest entry
        WeightEntry latest = allEntries.get(allEntries.size() - 1);
        double latestWeight = latest.getWeightKg();
        response.setLatestWeightKg(round(latestWeight, 1));

        // 4) Compute weight change in last 7 days (if we have some data)
        LocalDate today = LocalDate.now();
        LocalDate sevenDaysAgo = today.minusDays(7);

        List<WeightEntry> lastWeekEntries =
                repository.findByUserIdAndEntryDateBetweenOrderByEntryDateAsc(
                        userId, sevenDaysAgo, today);

        double startWeight = lastWeekEntries.stream()
                .min(Comparator.comparing(WeightEntry::getEntryDate))
                .map(WeightEntry::getWeightKg)
                .orElse(latestWeight); // if no entries in last 7 days, change = 0

        double weightChange = latestWeight - startWeight;
        response.setWeightChangeLast7Days(round(weightChange, 1));

        // 5) Compute BMI only if we can safely get a height
        Double heightCm = userProfileClient.getUserHeightCm(userId); ;
        try {
            heightCm = userProfileClient.getUserHeightCm(userId);
        } catch (Exception ex) {
            // log if you want
        }

        if (heightCm != null && heightCm > 0) {
            double heightM = heightCm / 100.0;
            double bmi = latestWeight / (heightM * heightM);
            response.setBmi(round(bmi, 1));
        } else {
            // if height is missing or invalid, just leave BMI as null
            response.setBmi(null);
        }

        return response;
    }

    // ✅ 3) Helper
    private double round(double value, int scale) {
        double factor = Math.pow(10, scale);
        return Math.round(value * factor) / factor;
    }
}
