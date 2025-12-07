package com.example.nutritionservice.repository;

import com.example.nutritionservice.domain.NutritionEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface NutritionEntryRepository extends JpaRepository<NutritionEntry, Long> {

    List<NutritionEntry> findByUserIdAndEntryDate(Long userId, LocalDate entryDate);

}
