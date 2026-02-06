package com.spaceops.dashboard.service;

import com.spaceops.dashboard.model.Launch;
import com.spaceops.dashboard.repository.LaunchRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;

@Service
public class LaunchService {
    private final LaunchRepository repository;
    private final RestTemplate restTemplate;
    
    @Value("${launches.api.url}")
    private String launchUrl;

    public LaunchService(LaunchRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public List<Launch> fetchAndStoreUpcoming() {
        try {
            Map<String, Object> response = restTemplate.getForObject(launchUrl, Map.class);
            if (response != null && response.containsKey("results")) {
                List<Map<String, Object>> results = (List<Map<String, Object>>) response.get("results");
                repository.deleteAll();
                for (Map<String, Object> item : results) {
                    Map<String, Object> serviceProvider = (Map<String, Object>) item.get("launch_service_provider");
                    
                    Launch launch = Launch.builder()
                            .name((String) item.get("name"))
                            .provider(serviceProvider != null ? (String) serviceProvider.get("name") : "Unknown")
                            .date(ZonedDateTime.parse((String) item.get("net")).toLocalDateTime())
                            .status(((Map<String, Object>) item.get("status")).get("name").toString())
                            .build();
                    repository.save(launch);
                }
            }
        } catch (Exception e) {
            // Log error or handle fallback
        }
        return repository.findAll();
    }

    public List<Launch> getUpcomingLaunches() {
        return repository.findAll();
    }
}
