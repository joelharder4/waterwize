package com.waterwize.repository;

import com.waterwize.model.Stream;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for accessing streams.
 */
public interface StreamRepository extends JpaRepository<Stream, Integer> {
    // Additional query methods can be defined here if needed
}
