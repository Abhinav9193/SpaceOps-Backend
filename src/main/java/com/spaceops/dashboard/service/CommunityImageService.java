package com.spaceops.dashboard.service;

import com.spaceops.dashboard.model.CommunityImage;
import com.spaceops.dashboard.repository.CommunityImageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
public class CommunityImageService {
    
    private static final Logger logger = LoggerFactory.getLogger(CommunityImageService.class);
    
    private final CommunityImageRepository communityImageRepository;
    
    @Value("${upload.directory}")
    private String uploadDirectory;
    
    public CommunityImageService(CommunityImageRepository communityImageRepository) {
        this.communityImageRepository = communityImageRepository;
    }
    
    /**
     * Upload community image
     */
    public CommunityImage uploadImage(MultipartFile file, String title, String description, String uploaderName) throws IOException {
        // Create upload directory if it doesn't exist
        Path uploadPath = Paths.get(uploadDirectory);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        // Generate unique filename
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename != null && originalFilename.contains(".") 
                ? originalFilename.substring(originalFilename.lastIndexOf(".")) 
                : ".jpg";
        String filename = UUID.randomUUID().toString() + extension;
        
        // Save file
        Path filePath = uploadPath.resolve(filename);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        
        // Create database entry
        CommunityImage image = new CommunityImage();
        image.setTitle(title);
        image.setDescription(description);
        image.setImageUrl("/uploads/" + filename); // Relative URL
        image.setUploaderName(uploaderName);
        
        return communityImageRepository.save(image);
    }
    
    /**
     * Get all community images
     */
    public List<CommunityImage> getAllImages() {
        return communityImageRepository.findAllByOrderByUploadedAtDesc();
    }
    
    /**
     * Get image by ID
     */
    public CommunityImage getImageById(Long id) {
        return communityImageRepository.findById(id).orElse(null);
    }
    
    /**
     * Get images by uploader
     */
    public List<CommunityImage> getImagesByUploader(String uploaderName) {
        return communityImageRepository.findByUploaderNameOrderByUploadedAtDesc(uploaderName);
    }
    
    /**
     * Delete image
     */
    public boolean deleteImage(Long id) {
        return communityImageRepository.findById(id)
                .map(image -> {
                    // Delete file from filesystem
                    try {
                        String filename = image.getImageUrl().replace("/uploads/", "");
                        Path filePath = Paths.get(uploadDirectory).resolve(filename);
                        Files.deleteIfExists(filePath);
                    } catch (IOException e) {
                        logger.error("Error deleting file: {}", e.getMessage());
                    }
                    
                    // Delete from database
                    communityImageRepository.deleteById(id);
                    return true;
                })
                .orElse(false);
    }
}
