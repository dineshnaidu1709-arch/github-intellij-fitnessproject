package com.example.activityservice.api1;

import com.example.activityservice.api.dto.ActivityCreateRequest;
import com.example.activityservice.api.dto.ActivityDailySummaryResponse;
import com.example.activityservice.domain.Activity;
import com.example.activityservice.service.ActivityService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/activities")
@CrossOrigin(origins = "*")
public class ActivityController {

    private final ActivityService service;

    public ActivityController(ActivityService service) {
        this.service = service;
    }

    @PostMapping
    public Activity createActivity(@Valid @RequestBody ActivityCreateRequest request) {
        return service.createActivity(request);
    }

    @GetMapping("/daily")
    public List<Activity> getDailyActivities(
            @RequestParam Long userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return service.getDailyActivities(userId, date);
    }

    @GetMapping("/daily-summary")
    public ActivityDailySummaryResponse getDailySummary(
            @RequestParam Long userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return service.getDailySummary(userId, date);
    }
}
