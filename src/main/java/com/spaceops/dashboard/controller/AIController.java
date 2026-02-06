package com.spaceops.dashboard.controller;

import com.spaceops.dashboard.model.AISummary;
import com.spaceops.dashboard.service.AISummaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AIController {
    
    private final AISummaryService aiSummaryService;
    
    public AIController(AISummaryService aiSummaryService) {
        this.aiSummaryService = aiSummaryService;
    }
    
    /**
     * Get today's AI summary
     */
    @GetMapping("/daily-summary")
    public ResponseEntity<AISummary> getDailySummary() {
        AISummary summary = aiSummaryService.getTodaySummary();
        return ResponseEntity.ok(summary);
    }
    
    /**
     * Get summary by date
     */
    @GetMapping("/summary/{date}")
    public ResponseEntity<AISummary> getSummaryByDate(@PathVariable String date) {
        AISummary summary = aiSummaryService.getSummaryByDate(date);
        if (summary != null) {
            return ResponseEntity.ok(summary);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Manually trigger summary generation
     */
    @PostMapping("/generate-summary")
    public ResponseEntity<AISummary> generateSummary() {
        AISummary summary = aiSummaryService.generateDailySummary();
        return ResponseEntity.ok(summary);
    }
}
