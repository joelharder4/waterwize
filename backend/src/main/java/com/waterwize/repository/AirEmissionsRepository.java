package com.waterwize.repository;

import com.waterwize.model.AirEmissionsBySite;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for accessing air emissions data.
 */
public interface AirEmissionsRepository extends JpaRepository<AirEmissionsBySite, Integer> {
    // Additional query methods can be defined here if needed
}
