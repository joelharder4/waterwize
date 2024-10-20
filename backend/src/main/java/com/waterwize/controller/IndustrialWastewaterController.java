package com.waterwize.controller;

import com.waterwize.model.IndustrialWastewaterByFacility;
import com.waterwize.service.IndustrialWastewaterService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for managing industrial wasterwater data.
 */
@RestController
public class IndustrialWastewaterController {
    private IndustrialWastewaterService service;

    /**
     * Instance of IndustrialWastewaterController.
     */
    @Autowired
    public IndustrialWastewaterController(IndustrialWastewaterService service) {
        this.service = service;
    }

    /**
     * Retrieves a list of all indsutrail waste water records.
     */
    @GetMapping("/api/wastewater/industrial-wastewater")
    public List<IndustrialWastewaterByFacility> getAllIndustrialWasterWater() {
        return service.getAllIndustrialWasterWater();
    }
}
