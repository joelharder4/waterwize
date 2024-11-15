package com.waterwize.respository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.waterwize.model.SiteLocation;
import com.waterwize.repository.SiteLocationRepository;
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
public class SiteLocationRepositoryIntegrationTest {

    @Autowired
    private SiteLocationRepository repository;

    private SiteLocation createSiteLocation() {

        SiteLocation site = new SiteLocation();
        site.setAddress("123 Guelph Road");
        site.setLatitude(57.55f);
        site.setLongitude(-24.00f);

        return site;

    }

    @Test
    @Order(1)
    void fetchAllSiteLocationsAndCount() {

        List<SiteLocation> siteLocations = repository.findAll();

        int numSites = siteLocations.size();

        assertEquals(numSites, 2);

    }

    @Test
    @Order(2)
    void deleteAllSiteLocations() {

        repository.deleteAllInBatch();

        List<SiteLocation> siteLocations = repository.findAll();

        int numSites = siteLocations.size();

        assertEquals(numSites, 0);

    }

    @Test
    @Order(3)
    void addNewSiteLocation() {

        SiteLocation site = createSiteLocation();

        repository.save(site);

        List<SiteLocation> siteLocations = repository.findAll();

        int numSites = siteLocations.size();

        assertEquals(numSites, 1);

    }

}
