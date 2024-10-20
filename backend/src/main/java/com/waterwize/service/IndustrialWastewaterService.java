package com.waterwize.service;

import com.waterwize.model.IndustrialWastewaterByFacility;
import com.waterwize.repository.IndustrialWastewaterRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class for managing industrial wastewater data.
 */
@Service
public class IndustrialWastewaterService {
    private IndustrialWastewaterRepository repository;

    /**
     * Constructs an instance of IndustrialWastewaterService.
     */
    @Autowired
    public IndustrialWastewaterService(IndustrialWastewaterRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieves a list of all industrial wastewater records by facility.
     */
    public List<IndustrialWastewaterByFacility> getAllIndustrialWasterWater() {
        return repository.findAll();
    }
}
