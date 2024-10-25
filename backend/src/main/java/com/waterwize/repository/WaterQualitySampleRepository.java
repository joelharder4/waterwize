package com.waterwize.repository;

import com.waterwize.model.WaterQualitySample;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for accessing streams.
 */
public interface WaterQualitySampleRepository extends JpaRepository<WaterQualitySample, Integer> {
    // Additional query methods can be defined here if needed
}
