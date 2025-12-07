package com.example.progressservice.api1;

import com.example.progressservice.api.dto.ProgressSummaryResponse;
import com.example.progressservice.api.dto.WeightEntryCreateRequest;
import com.example.progressservice.domain.WeightEntry;
import com.example.progressservice.service.ProgressService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/progress")
@CrossOrigin(origins = "*")
public class ProgressController {

    private final ProgressService service;

    public ProgressController(ProgressService service) {
        this.service = service;
    }

    @PostMapping("/weight-entries")
    public WeightEntry addWeightEntry(@Valid @RequestBody WeightEntryCreateRequest request) {
        return service.addWeightEntry(request);
    }

    @GetMapping("/summary")
    public ProgressSummaryResponse getProgressSummary(@RequestParam Long userId) {
        return service.getSummary(userId);
    }
}
