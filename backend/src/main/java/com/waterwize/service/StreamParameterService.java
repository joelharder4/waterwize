package com.waterwize.service;

import com.waterwize.model.StreamParameter;
import com.waterwize.repository.StreamParameterRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class for managing stream parameter statistical data (averages).
 */
@Service
public class StreamParameterService {
    private StreamParameterRepository repository;

    /**
     * Constructs an instance of StreamParameterService.
     */
    @Autowired
    public StreamParameterService(StreamParameterRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieves a list of all stream parameter records.
     */
    public List<StreamParameter> getAllStreamParameters() {
        return repository.findAll();
    }

    /**
     * Retrieves stream parameter data identified by its ID.
     */
    public StreamParameter getStreamParameterById(int id) {
        return repository.findById(id).orElse(null); // Returns null if not found
    }

    /**
     * Retrieves contaminant data identified by a parameter code.
     */
    public List<StreamParameter> getStreamParameterByCode(String code) {
        return repository.findByParameterCode(code); // Returns null if not found
    }

}
