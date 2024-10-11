package com.waterwize.controller;

import com.waterwize.model.AirEmissionsBySite;
import com.waterwize.service.AirEmissionsService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for managing air emissions data.
 */
@RestController
@RequestMapping("/api/air-emissions")
public class AirEmissionsController {
    private AirEmissionsService service;

    /**
     * Instance of AirEmissionsController.
     */
    @Autowired
    public AirEmissionsController(AirEmissionsService service) {
        this.service = service;
    }

    /**
     * Retrieves a list of all air emissions records.
     */
    @GetMapping
    public List<AirEmissionsBySite> getAllAirEmissions() {
        return service.getAllAirEmissions();
    }

    /**
     * Retrieves air emissions record by id.
     */
    @GetMapping("/{id}")
    public AirEmissionsBySite getAirEmissionsById(@PathVariable int id) {
        return service.getAirEmissionsById(id);
    }
}
