package com.waterwize.respository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.waterwize.model.SiteLocation;
import com.waterwize.service.SiteLocationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Temp.
 */
//@ActiveProfiles("test")
//@SpringBootTest
public class SiteLocationServiceTest {

    @Autowired
    private SiteLocationService siteLocationService;

    /*
    @Test
    void siteLocationIntegrationTestSrv() {

        assertEquals(siteLocationService.getAllSiteLocations().size(), 2);

    }
     */

    /*
    @Test
    void getSiteThatDoesNotExist() {

        SiteLocation site = siteLocationService.getSiteByAddress("123 Fairy Tale Lane");

        assertEquals(site, null);

    }
     */

}
