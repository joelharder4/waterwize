package com.waterwize.repository;

import com.waterwize.model.Site;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for accessing sites/facilities.
 */
public interface SiteRepository extends JpaRepository<Site, Integer> {
    // Additional query methods can be defined here if needed
}
