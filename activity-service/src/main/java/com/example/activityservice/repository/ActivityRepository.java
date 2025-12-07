package com.example.activityservice.repository;

import com.example.activityservice.domain.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {

    List<Activity> findByUserIdAndActivityDate(Long userId, LocalDate activityDate);
}
