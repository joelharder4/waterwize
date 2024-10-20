package com.waterwize.controller;

import com.waterwize.model.StreamWaterQuality;
import com.waterwize.service.StreamWaterQualityService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for managing stream water quality data.
 */
@RestController
public class StreamWaterQualityController {
    private StreamWaterQualityService service;

    /**
     * Instance of StreamWaterQualityController.
     */
    @Autowired
    public StreamWaterQualityController(StreamWaterQualityService service) {
        this.service = service;
    }

    /*
     * Retrieves a list of all stream water waulity records.
     */
    @GetMapping("/api/waterquality/stream-water-quality")
    public List<StreamWaterQuality> getAllStreamWaterQuality() {
        return service.getAllStreamWaterQuality();
    }
}
