package com.spaceops.dashboard.repository;

import com.spaceops.dashboard.model.NewsArticle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NewsArticleRepository extends JpaRepository<NewsArticle, Long> {
    
    Optional<NewsArticle> findByExternalId(String externalId);
    
    List<NewsArticle> findAllByOrderByPublishedAtDesc();
    
    List<NewsArticle> findBySourceOrderByPublishedAtDesc(String source);
    
    boolean existsByExternalId(String externalId);
}
