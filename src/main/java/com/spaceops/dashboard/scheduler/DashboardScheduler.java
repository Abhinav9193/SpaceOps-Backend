package com.spaceops.dashboard.scheduler;

import com.spaceops.dashboard.service.AsteroidService;
import com.spaceops.dashboard.service.LaunchService;
import com.spaceops.dashboard.service.SatelliteService;
import com.spaceops.dashboard.model.Log;
import com.spaceops.dashboard.repository.LogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DashboardScheduler {
    private static final Logger log = LoggerFactory.getLogger(DashboardScheduler.class);
    
    private final AsteroidService asteroidService;
    private final LaunchService launchService;
    private final SatelliteService satelliteService;
    private final LogRepository logRepository;

    public DashboardScheduler(AsteroidService asteroidService, 
                             LaunchService launchService,
                             SatelliteService satelliteService,
                             LogRepository logRepository) {
        this.asteroidService = asteroidService;
        this.launchService = launchService;
        this.satelliteService = satelliteService;
        this.logRepository = logRepository;
    }

    @jakarta.annotation.PostConstruct
    public void init() {
        updateData();
    }

    @Scheduled(fixedRate = 900000) // 15 minutes
    public void updateData() {
        log.info("Starting scheduled data update...");
        try {
            asteroidService.fetchAndStoreToday();
            launchService.fetchAndStoreUpcoming();
            satelliteService.fetchAndStoreSatellites();
            
            logRepository.save(Log.builder().message("Successfully updated space data from APIs").build());
            log.info("Data update completed successfully.");
        } catch (Exception e) {
            log.error("Error during scheduled update: {}", e.getMessage());
            logRepository.save(Log.builder().message("Failed to update data: " + e.getMessage()).build());
        }
    }
}
