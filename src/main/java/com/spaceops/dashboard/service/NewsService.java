package com.spaceops.dashboard.service;

import com.spaceops.dashboard.model.NewsArticle;
import com.spaceops.dashboard.repository.NewsArticleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Service
public class NewsService {
    
    private static final Logger logger = LoggerFactory.getLogger(NewsService.class);
    
    private final NewsArticleRepository newsArticleRepository;
    private final RestTemplate restTemplate;
    
    @Value("${spaceflight.news.url}")
    private String newsApiUrl;
    
    public NewsService(NewsArticleRepository newsArticleRepository) {
        this.newsArticleRepository = newsArticleRepository;
        this.restTemplate = new RestTemplate();
    }
    
    /**
     * Fetch news from Spaceflight News API and store in database
     */
    public void fetchAndStoreNews() {
        try {
            logger.info("Fetching news from Spaceflight News API...");
            
            String url = newsApiUrl + "?limit=50";
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            
            if (response != null && response.containsKey("results")) {
                List<Map<String, Object>> articles = (List<Map<String, Object>>) response.get("results");
                
                int newArticles = 0;
                for (Map<String, Object> article : articles) {
                    String externalId = String.valueOf(article.get("id"));
                    
                    // Skip if already exists
                    if (newsArticleRepository.existsByExternalId(externalId)) {
                        continue;
                    }
                    
                    NewsArticle newsArticle = new NewsArticle();
                    newsArticle.setExternalId(externalId);
                    newsArticle.setTitle((String) article.get("title"));
                    newsArticle.setSummary((String) article.get("summary"));
                    newsArticle.setImageUrl((String) article.get("image_url"));
                    newsArticle.setUrl((String) article.get("url"));
                    newsArticle.setSource((String) article.get("news_site"));
                    
                    // Parse published date
                    String publishedAtStr = (String) article.get("published_at");
                    if (publishedAtStr != null) {
                        try {
                            ZonedDateTime zonedDateTime = ZonedDateTime.parse(publishedAtStr);
                            newsArticle.setPublishedAt(zonedDateTime.toLocalDateTime());
                        } catch (Exception e) {
                            newsArticle.setPublishedAt(LocalDateTime.now());
                        }
                    }
                    
                    newsArticleRepository.save(newsArticle);
                    newArticles++;
                }
                
                logger.info("Successfully fetched and stored {} new articles", newArticles);
            }
            
        } catch (Exception e) {
            logger.error("Error fetching news: {}", e.getMessage(), e);
        }
    }
    
    /**
     * Get all news articles
     */
    public List<NewsArticle> getAllNews() {
        return newsArticleRepository.findAllByOrderByPublishedAtDesc();
    }
    
    /**
     * Get news by source
     */
    public List<NewsArticle> getNewsBySource(String source) {
        return newsArticleRepository.findBySourceOrderByPublishedAtDesc(source);
    }
    
    /**
     * Get news by ID
     */
    public NewsArticle getNewsById(Long id) {
        return newsArticleRepository.findById(id).orElse(null);
    }
}
