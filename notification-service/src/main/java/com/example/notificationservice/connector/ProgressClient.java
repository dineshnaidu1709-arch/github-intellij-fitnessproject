package com.example.notificationservice.connector;

import com.example.notificationservice.common.Connector;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClient;

@Connector
public class ProgressClient {

    private final RestClient restClient;
    private final String progressServiceBaseUrl;

    public ProgressClient(RestClient restClient,
                          @Value("${app.progress-service.base-url}") String progressServiceBaseUrl) {
        this.restClient = restClient;
        this.progressServiceBaseUrl = progressServiceBaseUrl;
    }

    public ProgressSummaryResponse getProgressSummary(Long userId) {
        String url = progressServiceBaseUrl + "/api/v1/progress/summary?userId=" + userId;
        return restClient.get()
                .uri(url)
                .retrieve()
                .body(ProgressSummaryResponse.class);
    }

    public static class ProgressSummaryResponse {
        private Long userId;
        private Double latestWeightKg;
        private Double bmi;
        private Double weightChangeLast7Days;

        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }

        public Double getLatestWeightKg() { return latestWeightKg; }
        public void setLatestWeightKg(Double latestWeightKg) { this.latestWeightKg = latestWeightKg; }

        public Double getBmi() { return bmi; }
        public void setBmi(Double bmi) { this.bmi = bmi; }

        public Double getWeightChangeLast7Days() { return weightChangeLast7Days; }
        public void setWeightChangeLast7Days(Double weightChangeLast7Days) {
            this.weightChangeLast7Days = weightChangeLast7Days;
        }
    }
}
