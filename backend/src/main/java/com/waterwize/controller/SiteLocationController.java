package com.waterwize.controller;

import com.waterwize.model.SiteLocation;
import com.waterwize.service.SiteLocationService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for managing SiteLocation Data.
 */
@RestController
public class SiteLocationController {
    private SiteLocationService service;

    /**
     * Instance of SiteLocationController.
     */
    @Autowired
    public SiteLocationController(SiteLocationService service) {
        this.service = service;
    }

    /**
     * Retrieves a list of all siteLocation records.
     */
    @GetMapping("/api/air-emissions/site-locations")
    public List<SiteLocation> getAllSiteLocations() {
        return service.getAllSiteLocations();
    }

    /**
     * Retrieves siteLocation record by id.
     */
    @GetMapping("/api/air-emissions/site-locations/{address}")
    public SiteLocation getSiteByAddress(@PathVariable String address) {
        return service.getSiteByAddress(address);
    }
}
