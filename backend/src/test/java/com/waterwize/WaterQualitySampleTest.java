package com.waterwize.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalTime;
import java.util.Date;
import org.junit.jupiter.api.Test;

/**
 * WaterQualitySample model Test.
 */
public class WaterQualitySampleTest {

    @Test
    public void testGetSetId() {
        WaterQualitySample sample = new WaterQualitySample();
        int id = 1;
        sample.setId(id);
        assertEquals(id, sample.getId());
    }

    @Test
    public void testGetSetLastUpdated() {
        WaterQualitySample sample = new WaterQualitySample();
        Date lastUpdated = new Date();
        sample.setLastUpdated(lastUpdated);
        assertEquals(lastUpdated, sample.getLastUpdated());
    }

    @Test
    public void testGetSetStation() {
        WaterQualitySample sample = new WaterQualitySample();
        String station = "Station Name";
        sample.setStation(station);
        assertEquals(station, sample.getStation());
    }

    @Test
    public void testGetSetParameter() {
        WaterQualitySample sample = new WaterQualitySample();
        String parameter = "Parameter Name";
        sample.setParameter(parameter);
        assertEquals(parameter, sample.getParameter());
    }

    @Test
    public void testGetSetParameterDescription() {
        WaterQualitySample sample = new WaterQualitySample();
        String parameterDescription = "Parameter Description it might be really long i'm not sure.";
        sample.setParameterDescription(parameterDescription);
        assertEquals(parameterDescription, sample.getParameterDescription());
    }

    @Test
    public void testGetSetDate() {
        WaterQualitySample sample = new WaterQualitySample();
        Date date = new Date();
        sample.setDate(date);
        assertEquals(date, sample.getDate());
    }

    @Test
    public void testGetSetTime() {
        WaterQualitySample sample = new WaterQualitySample();
        LocalTime time = LocalTime.now();
        sample.setTime(time);
        assertEquals(time, sample.getTime());
    }

    @Test
    public void testGetSetFieldNumber() {
        WaterQualitySample sample = new WaterQualitySample();
        String fieldNumber = "Field Number";
        sample.setFieldNumber(fieldNumber);
        assertEquals(fieldNumber, sample.getFieldNumber());
    }

    @Test
    public void testGetSetRemarkCode() {
        WaterQualitySample sample = new WaterQualitySample();
        String remarkCode = "Remark Code";
        sample.setRemarkCode(remarkCode);
        assertEquals(remarkCode, sample.getRemarkCode());
    }

    @Test
    public void testGetSetResult() {
        WaterQualitySample sample = new WaterQualitySample();
        String result = "Result";
        sample.setResult(result);
        assertEquals(result, sample.getResult());
    }

    @Test
    public void testGetSetQualifier() {
        WaterQualitySample sample = new WaterQualitySample();
        String qualifier = "Qualifier";
        sample.setQualifier(qualifier);
        assertEquals(qualifier, sample.getQualifier());
    }

    @Test
    public void testGetSetUnit() {
        WaterQualitySample sample = new WaterQualitySample();
        String unit = "km/L/second";
        sample.setUnit(unit);
        assertEquals(unit, sample.getUnit());
    }

    @Test
    public void testGetSetAnalyticalMethod() {
        WaterQualitySample sample = new WaterQualitySample();
        String analyticalMethod = "Analytical Method";
        sample.setAnalyticalMethod(analyticalMethod);
        assertEquals(analyticalMethod, sample.getAnalyticalMethod());
    }
}