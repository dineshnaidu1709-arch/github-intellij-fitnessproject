package com.example.notificationservice.api1;

import com.example.notificationservice.api.dto.ProgressEmailRequest;
import com.example.notificationservice.service.NotificationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.example.notificationservice.api.dto.TestEmailRequest;

@RestController
@RequestMapping("/api/v1/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    // POST /api/v1/notifications/test-email
    @PostMapping("/test-email")
    public String sendTestEmail(@RequestBody TestEmailRequest request) {
        service.sendTestEmail(request.getToEmail(), request.getSubject(), request.getBody());
        return "OK";
    }

    // POST /api/v1/notifications/weekly-progress?userId=1
    @PostMapping("/weekly-progress")
    public String sendWeeklyProgress(@RequestParam Long userId) {
        service.sendWeeklyProgressEmail(userId);
        return "OK";
    }
}

