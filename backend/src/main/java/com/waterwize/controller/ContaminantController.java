package com.waterwize.controller;

import com.waterwize.model.Contaminant;
import com.waterwize.service.ContaminantService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for managing contaminant data.
 */
@RestController
public class ContaminantController {
    private ContaminantService service;

    /**
     * Instance of ContaminantController.
     */
    @Autowired
    public ContaminantController(ContaminantService service) {
        this.service = service;
    }

    /**
     * Retrieves a list of all contaminant records.
     */
    @GetMapping("/api/air-emissions/contaminants")
    public List<Contaminant> getAllContaminants() {
        return service.getAllContaminants();
    }

    /**
     * Retrieves contaminant record by id.
     */
    @GetMapping("/api/air-emissions/contaminants/id/{id}")
    public Contaminant getContaminantById(@PathVariable int id) {
        return service.getContaminantById(id);
    }

    /**
     * Retrieves contaminant record by contaminant (name).
     */
    @GetMapping("/api/air-emissions/contaminants/name/{name}")
    public List<Contaminant> getContaminantByName(String name) {
        return service.getContaminantByName(name);
    }

}
