package com.spaceops.dashboard.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "gallery_images")
public class GalleryImage {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, length = 500)
    private String externalId; // NASA ID or unique identifier
    
    @Column(nullable = false, length = 500)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(nullable = false, length = 1000)
    private String imageUrl;
    
    @Column(length = 1000)
    private String hdImageUrl;
    
    @Column(length = 100)
    private String source; // NASA_APOD, NASA_IMAGE_API, etc.
    
    @Column(length = 50)
    private String mediaType; // image, video
    
    private LocalDateTime captureDate;
    
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    // Constructors
    public GalleryImage() {}
    
    public GalleryImage(String externalId, String title, String description, String imageUrl, 
                       String hdImageUrl, String source, String mediaType, LocalDateTime captureDate) {
        this.externalId = externalId;
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.hdImageUrl = hdImageUrl;
        this.source = source;
        this.mediaType = mediaType;
        this.captureDate = captureDate;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getExternalId() {
        return externalId;
    }
    
    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public String getHdImageUrl() {
        return hdImageUrl;
    }
    
    public void setHdImageUrl(String hdImageUrl) {
        this.hdImageUrl = hdImageUrl;
    }
    
    public String getSource() {
        return source;
    }
    
    public void setSource(String source) {
        this.source = source;
    }
    
    public String getMediaType() {
        return mediaType;
    }
    
    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }
    
    public LocalDateTime getCaptureDate() {
        return captureDate;
    }
    
    public void setCaptureDate(LocalDateTime captureDate) {
        this.captureDate = captureDate;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
