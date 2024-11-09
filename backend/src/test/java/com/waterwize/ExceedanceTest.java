package com.waterwize.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.Date;
import org.junit.jupiter.api.Test;

/**
 * Exceedance Test.
 */
public class ExceedanceTest {

    @Test
    public void testGetSetId() {
        Exceedance exceedance = new Exceedance();
        int id = 1;
        exceedance.setId(id);
        assertEquals(id, exceedance.getId());
    }

    @Test
    public void testGetSetSiteId() {
        Exceedance exceedance = new Exceedance();
        int siteId = 101;
        exceedance.setSiteId(siteId);
        assertEquals(siteId, exceedance.getSiteId());
    }

    @Test
    public void testGetSetExceedanceType() {
        Exceedance exceedance = new Exceedance();
        String exceedanceType = "Noise Level";
        exceedance.setExceedanceType(exceedanceType);
        assertEquals(exceedanceType, exceedance.getExceedanceType());
    }

    @Test
    public void testGetSetStartDate() {
        Exceedance exceedance = new Exceedance();
        Date startDate = new Date();
        exceedance.setStartDate(startDate);
        assertEquals(startDate, exceedance.getStartDate());
    }

    @Test
    public void testGetSetEndDate() {
        Exceedance exceedance = new Exceedance();
        Date endDate = new Date();
        exceedance.setEndDate(endDate);
        assertEquals(endDate, exceedance.getEndDate());
    }

    @Test
    public void testGetSetContaminant() {
        Exceedance exceedance = new Exceedance();
        String contaminant = "Carbon Monoxide";
        exceedance.setContaminant(contaminant);
        assertEquals(contaminant, exceedance.getContaminant());
    }

    @Test
    public void testGetSetContaminantLimit() {
        Exceedance exceedance = new Exceedance();
        BigDecimal contaminantLimit = new BigDecimal("3.14");
        exceedance.setContaminantLimit(contaminantLimit);
        assertEquals(contaminantLimit, exceedance.getContaminantLimit());
    }

    @Test
    public void testGetSetContaminantUnit() {
        Exceedance exceedance = new Exceedance();
        String contaminantUnit = "mg/L";
        exceedance.setContaminantUnit(contaminantUnit);
        assertEquals(contaminantUnit, exceedance.getContaminantUnit());
    }

    @Test
    public void testGetSetLimitFrequency() {
        Exceedance exceedance = new Exceedance();
        String limitFrequency = "Annual Average";
        exceedance.setLimitFrequency(limitFrequency);
        assertEquals(limitFrequency, exceedance.getLimitFrequency());
    }

    @Test
    public void testGetSetNumberOfExceedances() {
        Exceedance exceedance = new Exceedance();
        int numberOfExceedances = 5;
        exceedance.setNumberOfExceedances(numberOfExceedances);
        assertEquals(numberOfExceedances, exceedance.getNumberOfExceedances());
    }

    @Test
    public void testGetSetQuantityMinimum() {
        Exceedance exceedance = new Exceedance();
        BigDecimal quantityMinimum = new BigDecimal("0.01");
        exceedance.setQuantityMinimum(quantityMinimum);
        assertEquals(quantityMinimum, exceedance.getQuantityMinimum());
    }

    @Test
    public void testGetSetQuantityMaximum() {
        Exceedance exceedance = new Exceedance();
        BigDecimal quantityMaximum = new BigDecimal("500.0");
        exceedance.setQuantityMaximum(quantityMaximum);
        assertEquals(quantityMaximum, exceedance.getQuantityMaximum());
    }

    @Test
    public void testGetSetInternalAction() {
        Exceedance exceedance = new Exceedance();
        String internalAction = "Increase monitoring";
        exceedance.setInternalAction(internalAction);
        assertEquals(internalAction, exceedance.getInternalAction());
    }

    @Test
    public void testGetSetExternalAction() {
        Exceedance exceedance = new Exceedance();
        String externalAction = "Audit";
        exceedance.setExternalAction(externalAction);
        assertEquals(externalAction, exceedance.getExternalAction());
    }

    @Test
    public void testGetSetAirDispersionModeling() {
        Exceedance exceedance = new Exceedance();
        String airDispersionModeling = "Model A";
        exceedance.setAirDispersionModeling(airDispersionModeling);
        assertEquals(airDispersionModeling, exceedance.getAirDispersionModeling());
    }
}