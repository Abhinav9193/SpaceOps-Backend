package com.spaceops.dashboard.repository;

import com.spaceops.dashboard.model.GalleryImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GalleryImageRepository extends JpaRepository<GalleryImage, Long> {
    
    Optional<GalleryImage> findByExternalId(String externalId);
    
    List<GalleryImage> findAllByOrderByCaptureDateDesc();
    
    List<GalleryImage> findBySourceOrderByCaptureDateDesc(String source);
    
    List<GalleryImage> findByMediaTypeOrderByCaptureDateDesc(String mediaType);
    
    boolean existsByExternalId(String externalId);
}
