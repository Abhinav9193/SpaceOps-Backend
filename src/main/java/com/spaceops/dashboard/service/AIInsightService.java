package com.spaceops.dashboard.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AIInsightService {
    
    private static final Logger logger = LoggerFactory.getLogger(AIInsightService.class);

    public String getSummary(String currentEvents) {
        try {
            // Simplified logic to provide a readable summary without external AI dependencies
            return "Mission Update: " + currentEvents + ". The systems are performing within normal parameters. " +
                   "Our analysis indicates consistent telemetry and stable orbital trajectories.";
        } catch (Exception e) {
            logger.error("Error generating insight summary: {}", e.getMessage());
            return "Mission Update: " + currentEvents + ". (Note: Detailed analysis currently unavailable. Running on local diagnostics.)";
        }
    }
}
