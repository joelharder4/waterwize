package com.waterwize.controller;

import com.waterwize.model.StreamParameter;
import com.waterwize.service.StreamParameterService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for managing stream parameter data.
 */
@RestController
public class StreamParameterController {
    private StreamParameterService service;

    /**
     * Instance of StreamParameterController.
     */
    @Autowired
    public StreamParameterController(StreamParameterService service) {
        this.service = service;
    }

    /**
     * Retrieves a list of all stream parameter records.
     */
    @GetMapping("/api/stream-quality/streamParameters")
    public List<StreamParameter> getAllStreamParameters() {
        return service.getAllStreamParameters();
    }

    /**
     * Retrieves parameter record by id.
     */
    @GetMapping("/api/stream-quality/streamParameters/id/{id}")
    public StreamParameter getStreamParameterById(@PathVariable int id) {
        return service.getStreamParameterById(id);
    }

    /**
     * Retrieves parameter record by parameter code.
     */
    @GetMapping("/api/stream-quality/streamParameters/code/{code}")
    public List<StreamParameter> getStreamParameterByCode(String code) {
        return service.getStreamParameterByCode(code);
    }

}
