package com.waterwize.controller;

import com.waterwize.model.Exceedance;
import com.waterwize.service.ExceedanceService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for managing exceedance data.
 */
@RestController
public class ExceedanceController {
    private ExceedanceService service;

    /**
     * Instance of ExceedanceController.
     */
    @Autowired
    public ExceedanceController(ExceedanceService service) {
        this.service = service;
    }

    /**
     * Retrieves a list of all exceedance records.
     */
    @GetMapping("/api/air-emissions/exceedances")
    public List<Exceedance> getAllExceedances() {
        return service.getAllExceedances();
    }

    /**
     * Retrieves exceedance record by id.
     */
    @GetMapping("/api/air-emissions/exceedances/{id}")
    public Exceedance getExceedanceById(@PathVariable int id) {
        return service.getExceedanceById(id);
    }

}
