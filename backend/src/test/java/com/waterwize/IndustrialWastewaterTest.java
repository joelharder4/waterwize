package com.waterwize.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.Date;
import org.junit.jupiter.api.Test;

/**
 * IndustrialWastewater model Test.
 */
public class IndustrialWastewaterTest {

    @Test
    public void testGetSetId() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        int id = 2;
        indWastewater.setId(id);
        assertEquals(id, indWastewater.getId());
    }

    @Test
    public void testGetSetLastUpdate() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        Date lastUpdated = new Date();
        indWastewater.setLastUpdated(lastUpdated);
        assertEquals(lastUpdated, indWastewater.getLastUpdated());
    }

    @Test
    public void testGetSetFacility() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String facility = "Facility Name";
        indWastewater.setFacility(facility);
        assertEquals(facility, indWastewater.getFacility());
    }

    @Test
    public void testGetSetCompanyCode() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String companyCode = "CompanyCode123";
        indWastewater.setCompanyCode(companyCode);
        assertEquals(companyCode, indWastewater.getCompanyCode());
    }

    @Test
    public void testGetSetMunicipality() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String municipality = "Municipality Name";
        indWastewater.setMunicipality(municipality);
        assertEquals(municipality, indWastewater.getMunicipality());
    }

    @Test
    public void testGetSetSampleDate() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String sampleDate = "2021-01-01";
        indWastewater.setSampleDate(sampleDate);
        assertEquals(sampleDate, indWastewater.getSampleDate());
    }

    @Test
    public void testGetSetControlPoint() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String controlPoint = "Control Point Name";
        indWastewater.setControlPoint(controlPoint);
        assertEquals(controlPoint, indWastewater.getControlPoint());
    }

    @Test
    public void testGetSetControlPointId() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String controlPointId = "ControlPointId123";
        indWastewater.setControlPointId(controlPointId);
        assertEquals(controlPointId, indWastewater.getControlPointId());
    }

    @Test
    public void testGetSetParameterName() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String parameterName = "Parameter Name";
        indWastewater.setParameterName(parameterName);
        assertEquals(parameterName, indWastewater.getParameterName());
    }

    @Test
    public void testGetSetParameterReportedAs() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String parameterReportedAs = "Parameter Reported As";
        indWastewater.setParameterReportedAs(parameterReportedAs);
        assertEquals(parameterReportedAs, indWastewater.getParameterReportedAs());
    }

    @Test
    public void testGetSetFrequency() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String frequency = "Frequency";
        indWastewater.setFrequency(frequency);
        assertEquals(frequency, indWastewater.getFrequency());
    }

    @Test
    public void testGetSetResultStructure() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String resultStructure = "Result Structure";
        indWastewater.setResultStructure(resultStructure);
        assertEquals(resultStructure, indWastewater.getResultStructure());
    }

    @Test
    public void testGetSetComponentType() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String componentType = "Component Type";
        indWastewater.setComponentType(componentType);
        assertEquals(componentType, indWastewater.getComponentType());
    }

    @Test
    public void testGetSetValue() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        BigDecimal value = new BigDecimal("3.14");
        indWastewater.setValue(value);
        assertEquals(value, indWastewater.getValue());
    }

    @Test
    public void testGetSetUnitOfMeasure() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String unitOfMeasure = "mg/L";
        indWastewater.setUnitOfMeasure(unitOfMeasure);
        assertEquals(unitOfMeasure, indWastewater.getUnitOfMeasure());
    }

    @Test
    public void testGetSetRegulation() {
        IndustrialWastewater indWastewater = new IndustrialWastewater();
        String regulation = "Regulation";
        indWastewater.setRegulation(regulation);
        assertEquals(regulation, indWastewater.getRegulation());
    }
}