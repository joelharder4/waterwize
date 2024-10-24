package com.waterwize.controller;

import com.waterwize.model.Site;
import com.waterwize.service.SiteService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for managing Site data.
 */
@RestController
public class SiteController {
    private SiteService service;

    /**
     * Instance of SiteController.
     */
    @Autowired
    public SiteController(SiteService service) {
        this.service = service;
    }

    /**
     * Retrieves a list of all site records.
     */
    @GetMapping("/api/air-emissions/sites")
    public List<Site> getAllSites() {
        return service.getAllSites();
    }

    /**
     * Retrieves site record by id.
     */
    @GetMapping("/api/air-emissions/sites/{id}")
    public Site getSiteById(@PathVariable int id) {
        return service.getSiteById(id);
    }
}
