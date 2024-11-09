package com.waterwize.repository;

import com.waterwize.model.Stream;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repository interface for accessing streams.
 */
public interface StreamRepository extends JpaRepository<Stream, Integer> {
    // Additional query methods can be defined here if needed

    /**
     * Returns all streams that have recorded samples.
     */
    @Query(value = "select * from stream where stream.station in "
           + "(select distinct station from water_quality_sample);", nativeQuery = true)
    List<Stream> findAllStationsWithRecords();

}
