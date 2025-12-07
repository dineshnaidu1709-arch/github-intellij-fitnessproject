package com.example.nutritionservice.api1;

import com.example.nutritionservice.api.dto.NutritionDailySummaryResponse;
import com.example.nutritionservice.api.dto.NutritionEntryCreateRequest;
import com.example.nutritionservice.domain.NutritionEntry;
import com.example.nutritionservice.service.NutritionService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/nutrition")
@CrossOrigin(origins = "*")
public class NutritionController {

    private final NutritionService service;

    public NutritionController(NutritionService service) {
        this.service = service;
    }

    @PostMapping(
            value = "/meals",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public NutritionEntry createEntry(@Valid @RequestBody NutritionEntryCreateRequest request) {
        return service.createEntry(request);
    }

    @GetMapping("/daily")
    public List<NutritionEntry> getDailyEntries(
            @RequestParam Long userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return service.getDailyEntries(userId, date);
    }

    @GetMapping("/daily-summary")
    public NutritionDailySummaryResponse getDailySummary(
            @RequestParam Long userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return service.getDailySummary(userId, date);
    }
}
