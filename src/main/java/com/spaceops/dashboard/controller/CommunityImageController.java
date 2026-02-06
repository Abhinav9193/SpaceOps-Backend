package com.spaceops.dashboard.controller;

import com.spaceops.dashboard.model.CommunityImage;
import com.spaceops.dashboard.service.CommunityImageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/community-images")
@CrossOrigin(origins = "*")
public class CommunityImageController {
    
    private final CommunityImageService communityImageService;
    
    public CommunityImageController(CommunityImageService communityImageService) {
        this.communityImageService = communityImageService;
    }
    
    /**
     * Upload a community image
     */
    @PostMapping
    public ResponseEntity<?> uploadImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam("title") String title,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam("uploaderName") String uploaderName) {
        
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("File is empty");
            }
            
            CommunityImage image = communityImageService.uploadImage(file, title, description, uploaderName);
            return ResponseEntity.status(HttpStatus.CREATED).body(image);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error uploading image: " + e.getMessage());
        }
    }
    
    /**
     * Get all community images
     */
    @GetMapping
    public ResponseEntity<List<CommunityImage>> getAllImages() {
        List<CommunityImage> images = communityImageService.getAllImages();
        return ResponseEntity.ok(images);
    }
    
    /**
     * Get image by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<CommunityImage> getImageById(@PathVariable Long id) {
        CommunityImage image = communityImageService.getImageById(id);
        if (image != null) {
            return ResponseEntity.ok(image);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Get images by uploader
     */
    @GetMapping("/uploader/{uploaderName}")
    public ResponseEntity<List<CommunityImage>> getImagesByUploader(@PathVariable String uploaderName) {
        List<CommunityImage> images = communityImageService.getImagesByUploader(uploaderName);
        return ResponseEntity.ok(images);
    }
    
    /**
     * Delete image
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImage(@PathVariable Long id) {
        boolean deleted = communityImageService.deleteImage(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
