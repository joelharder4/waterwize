package com.waterwize.respository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.waterwize.model.Site;
import com.waterwize.repository.SiteRepository;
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
public class SiteRepositoryIntegrationTest {

    @Autowired
    private SiteRepository repository;

    private Site createSite() {

        Site site = new Site();
        site.setId(5);
        site.setLastUpdated(new Date());
        site.setOwner("Santa Claus");
        site.setAddress("1 North Pole Avenue");
        site.setMunicipality("North Pole");
        site.setDistrict("Elf Land");
        site.setSector("Workshop");

        return site;

    }

    @Test
    @Order(1)
    void fetchAllSitesAndCount() {

        List<Site> sites = repository.findAll();

        int numSites = sites.size();

        assertEquals(numSites, 0);

    }

    @Test
    @Order(2)
    void addNewSite() {

        Site exc = createSite();

        repository.save(exc);

        List<Site> sites = repository.findAll();

        int numSites = sites.size();

        assertEquals(numSites, 1);

    }

    @Test
    @Order(3)
    void deleteAllSites() {

        repository.deleteAllInBatch();

        List<Site> sites = repository.findAll();

        int numSites = sites.size();

        assertEquals(numSites, 0);

    }


}
