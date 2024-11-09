package com.waterwize.service;

import com.waterwize.model.WaterQualitySample;
import com.waterwize.repository.WaterQualitySampleRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class for managing water sample data.
 */
@Service
public class WaterQualitySampleService {
    private WaterQualitySampleRepository repository;

    /**
     * Constructs an instance of WaterQualitySampleService.
     */
    @Autowired
    public WaterQualitySampleService(WaterQualitySampleRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieves a list of all sample records by site.
     */
    public List<WaterQualitySample> getAllWaterQualitySamples() {
        return repository.findAll();
    }

    /**
     * Retrieves a sample identified by its ID.
     */
    public WaterQualitySample getWaterQualitySampleById(int id) {
        return repository.findById(id).orElse(null); // Returns null if not found
    }

    /**
     * Retrieves the first sample with station station.
     */
    public WaterQualitySample getOneSampleForStation(String station) {
        return repository.findOneSampleForStation(station);
    }

}
