package com.waterwize.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Date;
import org.junit.jupiter.api.Test;

/**
 * Site model Test.
 */
public class SiteTest {

    @Test
    public void testGetSetId() {
        Site site = new Site();
        int id = 2;
        site.setId(id);
        assertEquals(id, site.getId());
    }

    @Test
    public void testGetSetLastUpdate() {
        Site site = new Site();
        Date lastUpdated = new Date();
        site.setLastUpdated(lastUpdated);
        assertEquals(lastUpdated, site.getLastUpdated());
    }

    @Test
    public void testGetSetOwner() {
        Site site = new Site();
        String owner = "Owner Name";
        site.setOwner(owner);
        assertEquals(owner, site.getOwner());
    }

    @Test
    public void testGetSetAddress() {
        Site site = new Site();
        String address = "Address of the site, 69 test rd";
        site.setAddress(address);
        assertEquals(address, site.getAddress());
    }

    @Test
    public void testGetSetMunicipality() {
        Site site = new Site();
        String municipality = "Municipality Name";
        site.setMunicipality(municipality);
        assertEquals(municipality, site.getMunicipality());
    }

    @Test
    public void testGetSetDistrict() {
        Site site = new Site();
        String district = "District Name";
        site.setDistrict(district);
        assertEquals(district, site.getDistrict());
    }

    @Test
    public void testGetSetSector() {
        Site site = new Site();
        String sector = "Sector Name";
        site.setSector(sector);
        assertEquals(sector, site.getSector());
    }
}