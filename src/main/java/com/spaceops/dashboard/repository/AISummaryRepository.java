package com.spaceops.dashboard.repository;

import com.spaceops.dashboard.model.AISummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AISummaryRepository extends JpaRepository<AISummary, Long> {
    
    Optional<AISummary> findBySummaryDate(String summaryDate);
    
    boolean existsBySummaryDate(String summaryDate);
}
