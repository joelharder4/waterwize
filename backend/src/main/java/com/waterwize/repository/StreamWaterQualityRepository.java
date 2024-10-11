package com.waterwize.repository;

import com.waterwize.model.StreamWaterQuality;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for accessing stream water quality data.
 */
public interface StreamWaterQualityRepository extends JpaRepository<StreamWaterQuality, Integer> {
    // Additional query methods can be defined here if needed
}
