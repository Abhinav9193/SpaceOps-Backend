package com.spaceops.dashboard.dto;

public class CommunityImageRequest {
    private String title;
    private String description;
    private String uploaderName;
    
    // Constructors
    public CommunityImageRequest() {}
    
    public CommunityImageRequest(String title, String description, String uploaderName) {
        this.title = title;
        this.description = description;
        this.uploaderName = uploaderName;
    }
    
    // Getters and Setters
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
    
    public String getUploaderName() {
        return uploaderName;
    }
    
    public void setUploaderName(String uploaderName) {
        this.uploaderName = uploaderName;
    }
}
