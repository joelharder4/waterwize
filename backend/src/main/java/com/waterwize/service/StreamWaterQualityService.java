package com.waterwize.service;

import com.waterwize.model.StreamWaterQuality;
import com.waterwize.repository.StreamWaterQualityRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class for managing stream water quality data.
 */
@Service
public class StreamWaterQualityService {
    private StreamWaterQualityRepository repository;

    /**
     * Constructs an instance of StreamWaterQualityService.
     *
     */
    @Autowired
    public StreamWaterQualityService(StreamWaterQualityRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieves a list of all stream water quality records.
     *
     */
    public List<StreamWaterQuality> getAllStreamWaterQuality() {
        return repository.findAll();
    }
}
