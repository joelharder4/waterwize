package com.waterwize.repository;

import com.waterwize.model.WaterQualitySample;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Repository interface for accessing stream samples.
 */
public interface WaterQualitySampleRepository extends JpaRepository<WaterQualitySample, Integer> {

    /**
     * Returns one water quality sample for a given station.
     */
    @Query(value = "select * from water_quality_sample wqs "
            + "where wqs.station = :station limit 1;", nativeQuery = true)
    WaterQualitySample findOneSampleForStation(@Param("station") String station);

}
