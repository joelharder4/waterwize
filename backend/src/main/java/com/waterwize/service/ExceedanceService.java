package com.waterwize.service;

import com.waterwize.model.Exceedance;
import com.waterwize.repository.ExceedanceRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class for managing exceedance record data.
 */
@Service
public class ExceedanceService {
    private ExceedanceRepository repository;

    /**
     * Constructs an instance of ExceedanceService.
     */
    @Autowired
    public ExceedanceService(ExceedanceRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieves a list of all exceedance records by site.
     */
    public List<Exceedance> getAllExceedances() {
        return repository.findAll();
    }

    /**
     * Retrieves exccedance data dentified by its ID.
     */
    public Exceedance getExceedanceById(int id) {
        return repository.findById(id).orElse(null); // Returns null if not found
    }
}
