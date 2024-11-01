package com.waterwize.service;

import com.waterwize.model.Contaminant;
import com.waterwize.repository.ContaminantRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class for managing contaminant statistical data (averages).
 */
@Service
public class ContaminantService {
    private ContaminantRepository repository;

    /**
     * Constructs an instance of ContaminantService.
     */
    @Autowired
    public ContaminantService(ContaminantRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieves a list of all contaminant records.
     */
    public List<Contaminant> getAllContaminants() {
        return repository.findAll();
    }

    /**
     * Retrieves contaminant data identified by its ID.
     */
    public Contaminant getContaminantById(int id) {
        return repository.findById(id).orElse(null); // Returns null if not found
    }

    /**
     * Retrieves contaminant data identified by a contamiant name.
     */
    public List<Contaminant> getContaminantByName(String name) {
        return repository.findByContaminant(name); // Returns null if not found
    }

}
