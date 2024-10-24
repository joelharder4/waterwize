package com.waterwize.service;

import com.waterwize.model.Site;
import com.waterwize.repository.SiteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class for managing site data.
 */
@Service
public class SiteService {
    private SiteRepository repository;

    /**
     * Constructs an instance of SiteService.
     */
    @Autowired
    public SiteService(SiteRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieves a list of all site records.
     */
    public List<Site> getAllSites() {
        return repository.findAll();
    }

    /**
     * Retrieves site data for a specific site identified by its ID.
     */
    public Site getSiteById(int id) {
        return repository.findById(id).orElse(null); // Returns null if not found
    }
}
