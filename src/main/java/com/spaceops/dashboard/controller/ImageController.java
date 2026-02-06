package com.spaceops.dashboard.controller;

import com.spaceops.dashboard.model.GalleryImage;
import com.spaceops.dashboard.service.ImageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/images")
@CrossOrigin(origins = "*")
public class ImageController {
    
    private final ImageService imageService;
    
    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }
    
    /**
     * Get all gallery images
     */
    @GetMapping
    public ResponseEntity<List<GalleryImage>> getAllImages() {
        List<GalleryImage> images = imageService.getAllImages();
        return ResponseEntity.ok(images);
    }
    
    /**
     * Get images by source
     */
    @GetMapping("/source/{source}")
    public ResponseEntity<List<GalleryImage>> getImagesBySource(@PathVariable String source) {
        List<GalleryImage> images = imageService.getImagesBySource(source);
        return ResponseEntity.ok(images);
    }
    
    /**
     * Get today's APOD
     */
    @GetMapping("/apod/today")
    public ResponseEntity<GalleryImage> getTodayAPOD() {
        GalleryImage apod = imageService.getTodayAPOD();
        if (apod != null) {
            return ResponseEntity.ok(apod);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Manually trigger APOD fetch
     */
    @PostMapping("/fetch/apod")
    public ResponseEntity<String> fetchAPOD() {
        imageService.fetchAPOD();
        return ResponseEntity.ok("APOD fetch triggered successfully");
    }
    
    /**
     * Manually trigger NASA images fetch
     */
    @PostMapping("/fetch/nasa")
    public ResponseEntity<String> fetchNASAImages() {
        imageService.fetchNASAImages();
        return ResponseEntity.ok("NASA images fetch triggered successfully");
    }
}
