package com.example.progressservice.connector;

import com.example.progressservice.connector.dto.UserProfileResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class UserProfileClient {

    private final RestTemplate restTemplate;
    private final String userServiceBaseUrl;

    public UserProfileClient(
            @Value("${app.user-service.base-url}") String userServiceBaseUrl) {
        this.userServiceBaseUrl = userServiceBaseUrl;
        this.restTemplate = new RestTemplate();
    }

    public Double getUserHeightCm(Long userId) {
        String url = userServiceBaseUrl + "/api/v1/users/" + userId + "/profile";
        UserProfileResponse profile =
                restTemplate.getForObject(url, UserProfileResponse.class);
        return (profile != null) ? profile.getHeightCm() : null;
    }
}
