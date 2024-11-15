package com.waterwize.respository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.waterwize.model.StreamParameter;
import com.waterwize.repository.StreamParameterRepository;
import java.math.BigDecimal;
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
public class StreamParameterRepositoryIntegrationTest {

    @Autowired
    private StreamParameterRepository repository;

    private StreamParameter createStreamParameter() {

        StreamParameter parameter = new StreamParameter();
        parameter.setId(5);
        parameter.setParameter("Param");
        parameter.setParameterCode("P1");
        parameter.setUnit("Meters");
        parameter.setAverage(new BigDecimal("12.55"));

        return parameter;

    }

    @Test
    @Order(1)
    void fetchAllStreamParametersAndCount() {

        List<StreamParameter> streamParams = repository.findAll();

        int numParams = streamParams.size();

        assertEquals(numParams, 1);

    }

    @Test
    @Order(2)
    void addNewStreamParameter() {

        StreamParameter parameter = createStreamParameter();

        repository.save(parameter);

        List<StreamParameter> streamParams = repository.findAll();

        int numParams = streamParams.size();

        assertEquals(numParams, 2);

    }

    @Test
    @Order(3)
    void deleteAllStreamParameters() {

        repository.deleteAllInBatch();

        List<StreamParameter> streamParams = repository.findAll();

        int numParams = streamParams.size();

        assertEquals(numParams, 0);

    }


}
