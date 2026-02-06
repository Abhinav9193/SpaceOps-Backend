package com.spaceops.dashboard.repository;

import com.spaceops.dashboard.model.CommunityImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommunityImageRepository extends JpaRepository<CommunityImage, Long> {
    
    List<CommunityImage> findAllByOrderByUploadedAtDesc();
    
    List<CommunityImage> findByUploaderNameOrderByUploadedAtDesc(String uploaderName);
}
