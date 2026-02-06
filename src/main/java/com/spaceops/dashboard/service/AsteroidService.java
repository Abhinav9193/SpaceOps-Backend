package com.spaceops.dashboard.service;

import com.spaceops.dashboard.model.Asteroid;
import com.spaceops.dashboard.repository.AsteroidRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class AsteroidService {
    private final AsteroidRepository repository;
    private final RestTemplate restTemplate;

    @Value("${nasa.api.key}")
    private String apiKey;

    public AsteroidService(AsteroidRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public List<Asteroid> fetchAndStoreToday() {
        String today = LocalDate.now().toString();
        String url = String.format("https://api.nasa.gov/neo/rest/v1/feed?start_date=%s&end_date=%s&api_key=%s", today, today, apiKey);
        
        Map<String, Object> response = restTemplate.getForObject(url, Map.class);
        if (response != null && response.containsKey("near_earth_objects")) {
            Map<String, List<Map<String, Object>>> neos = (Map<String, List<Map<String, Object>>>) response.get("near_earth_objects");
            List<Map<String, Object>> todayNeos = neos.get(today);
            
            if (todayNeos != null) {
                repository.deleteAll();
                for (Map<String, Object> neo : todayNeos) {
                    Map<String, Object> distMap = (Map<String, Object>) ((List<Map<String, Object>>) neo.get("close_approach_data")).get(0).get("miss_distance");
                    Map<String, Object> sizeMap = (Map<String, Object>) neo.get("estimated_diameter");
                    Map<String, Object> meters = (Map<String, Object>) sizeMap.get("kilometers");
                    
                    Asteroid asteroid = Asteroid.builder()
                            .name((String) neo.get("name"))
                            .size((Double) meters.get("estimated_diameter_max"))
                            .distance(Double.parseDouble((String) distMap.get("kilometers")))
                            .danger((Boolean) neo.get("is_potentially_hazardous_asteroid"))
                            .build();
                    repository.save(asteroid);
                }
            }
        }
        return repository.findAll();
    }

    public List<Asteroid> getTodayAsteroids() {
        return repository.findAll();
    }
}
