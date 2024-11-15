package com.waterwize.respository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.waterwize.model.Exceedance;
import com.waterwize.repository.ExceedanceRepository;
import java.math.BigDecimal;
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
public class ExceedanceRepositoryIntegrationTest {

    @Autowired
    private ExceedanceRepository repository;

    private Exceedance createExceedance() {

        Exceedance exc = new Exceedance();
        exc.setId(5);
        exc.setSiteId(10);
        exc.setExceedanceType("TypeA");
        exc.setStartDate(new Date());
        exc.setEndDate(new Date());
        exc.setContaminant("Coal");
        exc.setContaminantLimit(new BigDecimal("100.00"));
        exc.setContaminantUnit("Grams");
        exc.setLimitFrequency("Monthly");
        exc.setNumberOfExceedances(2);
        exc.setQuantityMinimum(new BigDecimal("10.00"));
        exc.setQuantityMaximum(new BigDecimal("99.00"));
        exc.setInternalAction("Action");
        exc.setExternalAction("Action");
        exc.setAirDispersionModeling("Dispersion");

        return exc;

    }

    @Test
    @Order(1)
    void fetchAllExceedancesAndCount() {

        List<Exceedance> exceedances = repository.findAll();

        int numEcxs = exceedances.size();

        assertEquals(numEcxs, 0);

    }

    /*
    @Test
    @Order(2)
    void addNewExceedance() {

        Exceedance exc = createExceedance();

        repository.save(exc);

        List<Exceedance> exceedances = repository.findAll();

        int numEcxs = exceedances.size();

        assertEquals(numEcxs, 1);

    }
    */

    @Test
    @Order(2)
    void deleteAllExceedances() {

        repository.deleteAllInBatch();

        List<Exceedance> exceedances = repository.findAll();

        int numEcxs = exceedances.size();

        assertEquals(numEcxs, 0);

    }


}
