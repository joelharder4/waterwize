package com.waterwize.respository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.waterwize.model.WaterQualitySample;
import com.waterwize.repository.WaterQualitySampleRepository;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Temp.
 */
@ActiveProfiles("integration")
@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class WaterQualitySampleRepositoryIntegrationTest {

    @Autowired
    private WaterQualitySampleRepository repository;

    private WaterQualitySample createWaterQualitySample() {

        WaterQualitySample sample = new WaterQualitySample();
        sample.setId(5);
        sample.setLastUpdated(new Date());
        sample.setStation("Station");
        sample.setParameter("ParamA");
        sample.setParameterDescription("Parameter A");
        sample.setDate(new Date());
        sample.setTime(LocalTime.now());
        sample.setFieldNumber("Num");
        sample.setRemarkCode("Code");
        sample.setResult("Result");
        sample.setQualifier("Qual");
        sample.setUnit("Unit");
        sample.setAnalyticalMethod("Method");

        return sample;

    }

    @Test
    @Order(1)
    void fetchAllWaterQualitySamplesAndCount() {

        List<WaterQualitySample> samples = repository.findAll();

        int numWaterQualitySamples = samples.size();

        assertEquals(numWaterQualitySamples, 0);

    }

    @Test
    @Order(2)
    void addNewWaterQualitySample() {

        WaterQualitySample sample = createWaterQualitySample();

        repository.save(sample);

        List<WaterQualitySample> samples = repository.findAll();

        int numWaterQualitySamples = samples.size();

        assertEquals(numWaterQualitySamples, 1);

    }

    @Test
    @Order(3)
    void fetcherSampleForStationThatDoesNotExist() {

        WaterQualitySample sample = repository.findOneSampleForStation("4815162342");

        assertEquals(sample, null);

    }

    @Test
    @Order(4)
    void deleteAllWaterQualitySamples() {

        repository.deleteAllInBatch();

        List<WaterQualitySample> samples = repository.findAll();

        int numWaterQualitySamples = samples.size();

        assertEquals(numWaterQualitySamples, 0);

    }


}
