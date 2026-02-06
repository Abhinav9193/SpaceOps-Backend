package com.spaceops.dashboard.controller;

import com.spaceops.dashboard.model.NewsArticle;
import com.spaceops.dashboard.service.NewsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/news")
@CrossOrigin(origins = "*")
public class NewsController {
    
    private final NewsService newsService;
    
    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }
    
    /**
     * Get all news articles
     */
    @GetMapping
    public ResponseEntity<List<NewsArticle>> getAllNews() {
        List<NewsArticle> news = newsService.getAllNews();
        return ResponseEntity.ok(news);
    }
    
    /**
     * Get news by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<NewsArticle> getNewsById(@PathVariable Long id) {
        NewsArticle news = newsService.getNewsById(id);
        if (news != null) {
            return ResponseEntity.ok(news);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Get news by source
     */
    @GetMapping("/source/{source}")
    public ResponseEntity<List<NewsArticle>> getNewsBySource(@PathVariable String source) {
        List<NewsArticle> news = newsService.getNewsBySource(source);
        return ResponseEntity.ok(news);
    }
    
    /**
     * Manually trigger news fetch
     */
    @PostMapping("/fetch")
    public ResponseEntity<String> fetchNews() {
        newsService.fetchAndStoreNews();
        return ResponseEntity.ok("News fetch triggered successfully");
    }
}
