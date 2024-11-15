package com.waterwize.respository;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.waterwize.model.Contaminant;
import com.waterwize.repository.ContaminantRepository;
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
public class ContaminantRepositoryIntegrationTest {

    @Autowired
    private ContaminantRepository contaminantRepository;


    private Contaminant createContaminant() {

        Contaminant contaminant = new Contaminant();
        contaminant.setContaminant("Coal");
        contaminant.setId(50);
        contaminant.setUnit("Grams");
        contaminant.setAverageMinimum(new BigDecimal("1.25"));
        contaminant.setAverageMaximum(new BigDecimal("99.99"));
        contaminant.setContaminantLimit(new BigDecimal("100.00"));

        return contaminant;

    }

    @Test
    @Order(1)
    void fetchAllContaminantsAndCount() {

        List<Contaminant> contaminants = contaminantRepository.findAll();

        int numContams = contaminants.size();

        assertEquals(numContams, 2);

    }

    @Test
    @Order(2)
    void deleteAllContaminants() {

        contaminantRepository.deleteAllInBatch();

        List<Contaminant> contaminants = contaminantRepository.findAll();

        int numContams = contaminants.size();

        assertEquals(numContams, 0);

    }

    @Test
    @Order(3)
    void addNewContaminant() {

        Contaminant contaminant = createContaminant();

        contaminantRepository.save(contaminant);

        List<Contaminant> found = contaminantRepository.findByContaminant("Coal");

        assertThat(found.isEmpty(), is(false));

        assertThat(found.get(0).getContaminant(), is("Coal"));

    }

}
