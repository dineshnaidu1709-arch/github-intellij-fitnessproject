package com.example.activityservice.service;

import com.example.activityservice.api.dto.ActivityCreateRequest;
import com.example.activityservice.api.dto.ActivityDailySummaryResponse;
import com.example.activityservice.domain.Activity;
import com.example.activityservice.repository.ActivityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class ActivityService {

    private final ActivityRepository repository;

    public ActivityService(ActivityRepository repository) {
        this.repository = repository;
    }

    public Activity createActivity(ActivityCreateRequest request) {
        Activity activity = new Activity();
        activity.setUserId(request.getUserId());
        activity.setActivityDate(
                request.getActivityDate() != null ? request.getActivityDate() : LocalDate.now()
        );
        activity.setActivityType(request.getActivityType());
        activity.setDurationMinutes(request.getDurationMinutes());
        activity.setSteps(request.getSteps());
        activity.setCalories(request.getCalories());
        activity.setSource(request.getSource());
        return repository.save(activity);
    }

    public List<Activity> getDailyActivities(Long userId, LocalDate date) {
        return repository.findByUserIdAndActivityDate(userId, date);
    }

    public ActivityDailySummaryResponse getDailySummary(Long userId, LocalDate date) {
        List<Activity> activities = repository.findByUserIdAndActivityDate(userId, date);
        int totalSteps = activities.stream()
                .mapToInt(a -> a.getSteps() == null ? 0 : a.getSteps())
                .sum();
        int totalCalories = activities.stream()
                .mapToInt(a -> a.getCalories() == null ? 0 : a.getCalories())
                .sum();
        int totalDuration = activities.stream()
                .mapToInt(a -> a.getDurationMinutes() == null ? 0 : a.getDurationMinutes())
                .sum();

        ActivityDailySummaryResponse response = new ActivityDailySummaryResponse();
        response.setUserId(userId);
        response.setActivityDate(date.toString());
        response.setTotalSteps(totalSteps);
        response.setTotalCalories(totalCalories);
        response.setTotalDurationMinutes(totalDuration);
        return response;
    }
}
