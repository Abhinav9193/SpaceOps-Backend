package com.spaceops.dashboard.dto;

public class BlogRequest {
    private String title;
    private String content;
    private String coverImageUrl;
    private String authorName;
    
    // Constructors
    public BlogRequest() {}
    
    public BlogRequest(String title, String content, String coverImageUrl, String authorName) {
        this.title = title;
        this.content = content;
        this.coverImageUrl = coverImageUrl;
        this.authorName = authorName;
    }
    
    // Getters and Setters
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getCoverImageUrl() {
        return coverImageUrl;
    }
    
    public void setCoverImageUrl(String coverImageUrl) {
        this.coverImageUrl = coverImageUrl;
    }
    
    public String getAuthorName() {
        return authorName;
    }
    
    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }
}
