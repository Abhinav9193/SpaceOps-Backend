package com.spaceops.dashboard.repository;

import com.spaceops.dashboard.model.Asteroid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AsteroidRepository extends JpaRepository<Asteroid, Long> {
}
