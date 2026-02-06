package com.spaceops.dashboard.controller;

import com.spaceops.dashboard.dto.BlogRequest;
import com.spaceops.dashboard.model.Blog;
import com.spaceops.dashboard.service.BlogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
@CrossOrigin(origins = "*")
public class BlogController {
    
    private final BlogService blogService;
    
    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }
    
    /**
     * Create a new blog
     */
    @PostMapping
    public ResponseEntity<Blog> createBlog(@RequestBody BlogRequest request) {
        Blog blog = new Blog(
            request.getTitle(),
            request.getContent(),
            request.getCoverImageUrl(),
            request.getAuthorName()
        );
        Blog createdBlog = blogService.createBlog(blog);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBlog);
    }
    
    /**
     * Get all blogs
     */
    @GetMapping
    public ResponseEntity<List<Blog>> getAllBlogs() {
        List<Blog> blogs = blogService.getAllBlogs();
        return ResponseEntity.ok(blogs);
    }
    
    /**
     * Get blog by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Blog> getBlogById(@PathVariable Long id) {
        Blog blog = blogService.getBlogById(id);
        if (blog != null) {
            return ResponseEntity.ok(blog);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Get blogs by author
     */
    @GetMapping("/author/{authorName}")
    public ResponseEntity<List<Blog>> getBlogsByAuthor(@PathVariable String authorName) {
        List<Blog> blogs = blogService.getBlogsByAuthor(authorName);
        return ResponseEntity.ok(blogs);
    }
    
    /**
     * Update blog
     */
    @PutMapping("/{id}")
    public ResponseEntity<Blog> updateBlog(@PathVariable Long id, @RequestBody BlogRequest request) {
        Blog updatedBlog = new Blog(
            request.getTitle(),
            request.getContent(),
            request.getCoverImageUrl(),
            request.getAuthorName()
        );
        Blog blog = blogService.updateBlog(id, updatedBlog);
        if (blog != null) {
            return ResponseEntity.ok(blog);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Delete blog
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBlog(@PathVariable Long id) {
        boolean deleted = blogService.deleteBlog(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
