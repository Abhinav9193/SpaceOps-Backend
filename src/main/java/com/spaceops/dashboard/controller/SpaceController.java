package com.spaceops.dashboard.controller;

import com.spaceops.dashboard.dto.AISummaryRequest;
import com.spaceops.dashboard.dto.AISummaryResponse;
import com.spaceops.dashboard.dto.DashboardSummaryDTO;
import com.spaceops.dashboard.model.Asteroid;
import com.spaceops.dashboard.model.Launch;
import com.spaceops.dashboard.model.Satellite;
import com.spaceops.dashboard.service.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SpaceController {
    private final ISSService issService;
    private final AsteroidService asteroidService;
    private final LaunchService launchService;
    private final SatelliteService satelliteService;
    private final AIInsightService aiInsightService;

    public SpaceController(ISSService issService,
                          AsteroidService asteroidService,
                          LaunchService launchService,
                          SatelliteService satelliteService,
                          AIInsightService aiInsightService) {
        this.issService = issService;
        this.asteroidService = asteroidService;
        this.launchService = launchService;
        this.satelliteService = satelliteService;
        this.aiInsightService = aiInsightService;
    }

    @GetMapping("/iss/live")
    public Map<String, Object> getISS() {
        return issService.getLiveLocation();
    }

    @GetMapping("/asteroids/today")
    public List<Asteroid> getAsteroids() {
        return asteroidService.getTodayAsteroids();
    }

    @GetMapping("/launches/upcoming")
    public List<Launch> getLaunches() {
        return launchService.getUpcomingLaunches();
    }

    @GetMapping("/satellites")
    public List<Satellite> getSatellites() {
        return satelliteService.getAllSatellites();
    }

    @GetMapping("/dashboard/summary")
    public DashboardSummaryDTO getSummary() {
        return DashboardSummaryDTO.builder()
                .launchCount(launchService.getUpcomingLaunches().size())
                .asteroidCount(asteroidService.getTodayAsteroids().size())
                .satelliteCount(satelliteService.getAllSatellites().size())
                .build();
    }

    @PostMapping("/ai/summary")
    public AISummaryResponse getAISummary(@RequestBody AISummaryRequest request) {
        String events = request.getEvents() != null ? request.getEvents() : "No current events provided.";
        String summary = aiInsightService.getSummary(events);
        return new AISummaryResponse(summary);
    }
}
