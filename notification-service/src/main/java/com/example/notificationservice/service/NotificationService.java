package com.example.notificationservice.service;

import com.example.notificationservice.api.dto.ProgressEmailRequest;
import com.example.notificationservice.connector.ProgressClient;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.SimpleMailMessage;          // 👈 ADD THIS
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final JavaMailSender mailSender;
    private final ProgressClient progressClient;

    public NotificationService(JavaMailSender mailSender,
                               ProgressClient progressClient) {
        this.mailSender = mailSender;
        this.progressClient = progressClient;
    }

    public void sendTestEmail(String toEmail, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }


    public void sendProgressEmail(ProgressEmailRequest request) {
        ProgressClient.ProgressSummaryResponse summary =
                progressClient.getProgressSummary(request.getUserId());

        String subject = "Your Fitness Progress Summary";
        String body = buildEmailBody(summary);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");
            helper.setTo(request.getToEmail());
            helper.setSubject(subject);
            helper.setText(body, false);
            mailSender.send(message);
        } catch (MessagingException e) {
            throw new IllegalStateException("Failed to send email", e);
        }
    }

    public void sendWeeklyProgressEmail(Long userId) {
        ProgressClient.ProgressSummaryResponse summary =
                progressClient.getProgressSummary(userId);

        String body = buildEmailBody(summary);
        System.out.println("Weekly progress email would be sent for userId=" + userId);
        System.out.println(body);
    }

    private String buildEmailBody(ProgressClient.ProgressSummaryResponse summary) {
        if (summary == null) {
            return "We could not load your progress summary at this time.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Here is your latest fitness progress summary:\n\n");
        sb.append("Latest weight: ").append(summary.getLatestWeightKg()).append(" kg\n");
        sb.append("BMI: ").append(summary.getBmi()).append("\n");
        sb.append("Weight change (last 7 days): ")
                .append(summary.getWeightChangeLast7Days())
                .append(" kg\n\n");
        sb.append("Keep going!");
        return sb.toString();
    }
}
