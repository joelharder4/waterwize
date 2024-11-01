package com.waterwize.repository;

import com.waterwize.model.SiteLocation;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for accessing industrial wastewater data.
 */
public interface SiteLocationRepository extends JpaRepository<SiteLocation, String> {
    // Additional query methods can be defined here if needed
}
