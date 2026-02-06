package com.spaceops.dashboard.service;

import com.spaceops.dashboard.model.Blog;
import com.spaceops.dashboard.repository.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {
    
    private final BlogRepository blogRepository;
    
    public BlogService(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }
    
    /**
     * Create a new blog post
     */
    public Blog createBlog(Blog blog) {
        return blogRepository.save(blog);
    }
    
    /**
     * Get all blogs
     */
    public List<Blog> getAllBlogs() {
        return blogRepository.findAllByOrderByCreatedAtDesc();
    }
    
    /**
     * Get blog by ID
     */
    public Blog getBlogById(Long id) {
        return blogRepository.findById(id).orElse(null);
    }
    
    /**
     * Get blogs by author
     */
    public List<Blog> getBlogsByAuthor(String authorName) {
        return blogRepository.findByAuthorNameOrderByCreatedAtDesc(authorName);
    }
    
    /**
     * Update blog
     */
    public Blog updateBlog(Long id, Blog updatedBlog) {
        return blogRepository.findById(id)
                .map(blog -> {
                    blog.setTitle(updatedBlog.getTitle());
                    blog.setContent(updatedBlog.getContent());
                    blog.setCoverImageUrl(updatedBlog.getCoverImageUrl());
                    return blogRepository.save(blog);
                })
                .orElse(null);
    }
    
    /**
     * Delete blog
     */
    public boolean deleteBlog(Long id) {
        if (blogRepository.existsById(id)) {
            blogRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
