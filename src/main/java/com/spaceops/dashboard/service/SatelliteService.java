package com.spaceops.dashboard.service;

import com.spaceops.dashboard.model.Satellite;
import com.spaceops.dashboard.repository.SatelliteRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.ArrayList;

@Service
public class SatelliteService {
    private final SatelliteRepository repository;
    private final RestTemplate restTemplate;
    
    @Value("${satellites.api.url}")
    private String tleUrl;

    public SatelliteService(SatelliteRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public List<Satellite> fetchAndStoreSatellites() {
        try {
            String data = restTemplate.getForObject(tleUrl, String.class);
            if (data != null) {
                String[] lines = data.split("\r?\n");
                repository.deleteAll();
                List<Satellite> satellites = new ArrayList<>();
                // TLE is 3 lines per satellite
                for (int i = 0; i < Math.min(lines.length, 300); i += 3) {
                    if (i + 2 >= lines.length) break;
                    String name = lines[i].trim();
                    String line1 = lines[i+1];
                    String line2 = lines[i+2];
                    
                    Satellite satellite = Satellite.builder()
                            .name(name)
                            .orbitData(line1 + "\n" + line2)
                            .build();
                    satellites.add(satellite);
                }
                repository.saveAll(satellites);
            }
        } catch (Exception e) {
            // Log error
        }
        return repository.findAll();
    }

    public List<Satellite> getAllSatellites() {
        return repository.findAll();
    }
}
