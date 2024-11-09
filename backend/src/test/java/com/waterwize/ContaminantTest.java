package com.waterwize.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

/**
 * Contaminant Test.
 */
public class ContaminantTest {

    @Test
    public void testGetSetId() {
        Contaminant contaminant = new Contaminant();
        int id = 1;
        contaminant.setId(id);
        assertEquals(id, contaminant.getId());
    }

    @Test
    public void testGetSetContaminant() {
        Contaminant contaminant = new Contaminant();
        String contaminantName = "Lead";
        contaminant.setContaminant(contaminantName);
        assertEquals(contaminantName, contaminant.getContaminant());
    }

    @Test
    public void testGetSetUnit() {
        Contaminant contaminant = new Contaminant();
        String unit = "mg/L";
        contaminant.setUnit(unit);
        assertEquals(unit, contaminant.getUnit());
    }

    @Test
    public void testGetSetAverageMinimum() {
        Contaminant contaminant = new Contaminant();
        BigDecimal averageMinimum = new BigDecimal("3.14");
        contaminant.setAverageMinimum(averageMinimum);
        assertEquals(averageMinimum, contaminant.getAverageMinimum());
    }

    @Test
    public void testGetSetAverageMaximum() {
        Contaminant contaminant = new Contaminant();
        BigDecimal averageMaximum = new BigDecimal("3.14");
        contaminant.setAverageMaximum(averageMaximum);
        assertEquals(averageMaximum, contaminant.getAverageMaximum());
    }

    @Test
    public void testGetSetContaminantLimit() {
        Contaminant contaminant = new Contaminant();
        BigDecimal contaminantLimit = new BigDecimal("0.0000010");
        contaminant.setContaminantLimit(contaminantLimit);
        assertEquals(contaminantLimit, contaminant.getContaminantLimit());
    }
}