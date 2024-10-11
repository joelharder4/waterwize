package com.waterwize.repository;

import com.waterwize.model.IndustrialWastewaterByFacility;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for accessing industrial wastewater data.
 */
public interface IndustrialWastewaterRepository extends
        JpaRepository<IndustrialWastewaterByFacility, Integer> {
    // Additional query methods can be defined here if needed
}
