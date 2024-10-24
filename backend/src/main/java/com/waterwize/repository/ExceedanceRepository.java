package com.waterwize.repository;

import com.waterwize.model.Exceedance;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for accessing emission exceedance records.
 */
public interface ExceedanceRepository extends JpaRepository<Exceedance, Integer> {
    // Additional query methods can be defined here if needed
}
