package com.waterwize.repository;

import com.waterwize.model.Contaminant;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for accessing contaminant records.
 */
public interface ContaminantRepository extends JpaRepository<Contaminant, Integer> {

    /**
     * Fetches all contaminants that match the contaminant name 'name'.
     */
    List<Contaminant> findByContaminant(String name);

}
