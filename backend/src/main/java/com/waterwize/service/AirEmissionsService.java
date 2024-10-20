package com.waterwize.service;

import com.waterwize.model.AirEmissionsBySite;
import com.waterwize.repository.AirEmissionsRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class for managing air emissions data.
 */
@Service
public class AirEmissionsService {
    private AirEmissionsRepository repository;

    /**
     * Constructs an instance of AirEmissionsService.
     */
    @Autowired
    public AirEmissionsService(AirEmissionsRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieves a list of all air emissions records by site.
     */
    public List<AirEmissionsBySite> getAllAirEmissions() {
        return repository.findAll();
    }

    /**
     * Retrieves air emissions data for a specific site identified by its ID.
     */
    public AirEmissionsBySite getAirEmissionsById(int id) {
        return repository.findById(id).orElse(null); // Returns null if not found
    }
}
