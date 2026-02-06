package com.spaceops.dashboard.service;

import com.spaceops.dashboard.model.AISummary;
import com.spaceops.dashboard.repository.AISummaryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Random;

@Service
public class AISummaryService {
    
    private static final Logger logger = LoggerFactory.getLogger(AISummaryService.class);
    
    private final AISummaryRepository aiSummaryRepository;
    private final Random random = new Random();
    
    // Pre-written engaging summaries
    private final String[] summaries = {
        "Today in space: The International Space Station continues its orbit 408km above Earth, completing a full revolution every 90 minutes. Meanwhile, NASA's James Webb Space Telescope is capturing breathtaking images of distant galaxies, revealing the universe's ancient secrets!",
        
        "Exciting times in space exploration! Multiple space agencies are preparing for upcoming missions to the Moon and Mars. The ISS crew is conducting groundbreaking experiments in microgravity, and astronomers worldwide are tracking fascinating celestial events.",
        
        "Space never sleeps! Right now, satellites are beaming data back to Earth, rovers are exploring Mars, and the Hubble Space Telescope is peering into the depths of the cosmos. Join us in exploring the final frontier through stunning imagery and latest discoveries!",
        
        "The cosmos is alive with activity today! From monitoring near-Earth asteroids to studying distant exoplanets, space agencies are pushing the boundaries of human knowledge. Check out the latest space news and upcoming rocket launches!",
        
        "Welcome to another day of cosmic wonders! The ISS astronauts are conducting cutting-edge research, while ground-based telescopes scan the skies for new discoveries. Explore breathtaking space photography and stay updated with the latest missions!",
        
        "Today's space highlights: The James Webb Space Telescope continues to revolutionize our understanding of the universe, while preparations for future lunar missions are in full swing. Discover what's happening beyond our planet!",
        
        "Space exploration is reaching new heights! From commercial space flights to deep space missions, humanity's journey to the stars continues. Browse our gallery of stunning space images and track the ISS in real-time!",
        
        "The universe awaits! Today, scientists are analyzing data from Mars rovers, tracking asteroids, and planning future missions to explore our solar system and beyond. Join our community of space enthusiasts!"
    };
    
    public AISummaryService(AISummaryRepository aiSummaryRepository) {
        this.aiSummaryRepository = aiSummaryRepository;
    }
    
    /**
     * Generate daily AI summary
     */
    public AISummary generateDailySummary() {
        String today = LocalDate.now().toString();
        
        // Check if summary already exists for today
        if (aiSummaryRepository.existsBySummaryDate(today)) {
            return aiSummaryRepository.findBySummaryDate(today).orElse(null);
        }
        
        logger.info("Generating daily summary for {}", today);
        
        // Select a random engaging summary
        String summaryText = summaries[random.nextInt(summaries.length)];
        
        AISummary aiSummary = new AISummary(today, summaryText);
        return aiSummaryRepository.save(aiSummary);
    }
    
    /**
     * Get today's summary
     */
    public AISummary getTodaySummary() {
        String today = LocalDate.now().toString();
        return aiSummaryRepository.findBySummaryDate(today)
                .orElseGet(this::generateDailySummary);
    }
    
    /**
     * Get summary by date
     */
    public AISummary getSummaryByDate(String date) {
        return aiSummaryRepository.findBySummaryDate(date).orElse(null);
    }
}
