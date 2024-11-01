package com.waterwize.service;

import com.waterwize.model.SiteLocation;
import com.waterwize.repository.SiteLocationRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class for managing siteLocation data.
 */
@Service
public class SiteLocationService {
    private SiteLocationRepository repository;

    /**
     * Constructs an instance of SiteLocationService.
     */
    @Autowired
    public SiteLocationService(SiteLocationRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieves a list of all siteLocation records.
     */
    public List<SiteLocation> getAllSiteLocations() {
        return repository.findAll();
    }

    /**
     * Retrieves site data for a specific site identified by its ID.
     */
    public SiteLocation getSiteByAddress(String address) {
        return repository.findById(address).orElse(null); // Returns null if not found
    }
}
