package com.spaceops.dashboard.scheduler;

import com.spaceops.dashboard.service.AISummaryService;
import com.spaceops.dashboard.service.ImageService;
import com.spaceops.dashboard.service.LaunchService;
import com.spaceops.dashboard.service.NewsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DataFetchScheduler {
    
    private static final Logger logger = LoggerFactory.getLogger(DataFetchScheduler.class);
    
    private final NewsService newsService;
    private final ImageService imageService;
    private final AISummaryService aiSummaryService;
    private final LaunchService launchService;
    
    public DataFetchScheduler(NewsService newsService, 
                             ImageService imageService,
                             AISummaryService aiSummaryService,
                             LaunchService launchService) {
        this.newsService = newsService;
        this.imageService = imageService;
        this.aiSummaryService = aiSummaryService;
        this.launchService = launchService;
    }
    
    /**
     * Fetch news every 30 minutes
     */
    @Scheduled(fixedRate = 1800000) // 30 minutes in milliseconds
    public void fetchNews() {
        logger.info("Scheduled task: Fetching news...");
        newsService.fetchAndStoreNews();
    }
    
    /**
     * Fetch APOD daily at 2 AM
     */
    @Scheduled(cron = "0 0 2 * * *")
    public void fetchAPOD() {
        logger.info("Scheduled task: Fetching NASA APOD...");
        imageService.fetchAPOD();
    }
    
    /**
     * Fetch NASA images daily at 3 AM
     */
    @Scheduled(cron = "0 0 3 * * *")
    public void fetchNASAImages() {
        logger.info("Scheduled task: Fetching NASA Image Library...");
        imageService.fetchNASAImages();
    }
    
    /**
     * Generate AI summary daily at 1 AM
     */
    @Scheduled(cron = "0 0 1 * * *")
    public void generateAISummary() {
        logger.info("Scheduled task: Generating AI summary...");
        aiSummaryService.generateDailySummary();
    }
    
    /**
     * Fetch launches hourly
     */
    @Scheduled(fixedRate = 3600000) // 1 hour in milliseconds
    public void fetchLaunches() {
        logger.info("Scheduled task: Fetching upcoming launches...");
        launchService.fetchAndStoreUpcoming();
    }
    
    /**
     * Initial data fetch on startup (runs 1 minute after application starts)
     */
    @Scheduled(initialDelay = 60000, fixedDelay = Long.MAX_VALUE)
    public void initialDataFetch() {
        logger.info("Initial data fetch on startup...");
        newsService.fetchAndStoreNews();
        imageService.fetchAPOD();
        imageService.fetchNASAImages();
        aiSummaryService.generateDailySummary();
        launchService.fetchAndStoreUpcoming();
    }
}
