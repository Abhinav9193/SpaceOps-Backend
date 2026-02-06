package com.spaceops.dashboard.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class ISSService {
    private final RestTemplate restTemplate;
    
    @Value("${iss.api.url}")
    private String issUrl;

    public ISSService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Map<String, Object> getLiveLocation() {
        return restTemplate.getForObject(issUrl, Map.class);
    }
}
