package com.waterwize.controller;

import com.waterwize.model.WaterQualitySample;
import com.waterwize.service.WaterQualitySampleService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for managing Water Quality Sample data.
 */
@RestController
public class WaterQualitySampleController {
    private WaterQualitySampleService service;

    /**
     * Instance of WaterQualitySampleController.
     */
    @Autowired
    public WaterQualitySampleController(WaterQualitySampleService service) {
        this.service = service;
    }

    /**
     * Retrieves a list of all Water Quality Sample records.
     */
    @GetMapping("/api/stream-quality/samples")
    public List<WaterQualitySample> getAllWaterQualitySamples() {
        return service.getAllWaterQualitySamples();
    }

    /**
     * Retrieves water sample record by id.
     */
    @GetMapping("/api/stream-quality/samples/{id}")
    public WaterQualitySample getWaterQualitySampleById(@PathVariable int id) {
        return service.getWaterQualitySampleById(id);
    }

    /**
     * Retrieves one water quality sample for station station.
     */
    @GetMapping("/api/stream-quality/samples/sample/{station}")
    public WaterQualitySample getOneSampleForStation(@PathVariable String station) {
        return service.getOneSampleForStation(station);
    }

}
