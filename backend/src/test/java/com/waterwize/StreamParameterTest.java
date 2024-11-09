package com.waterwize.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

/**
 * StreamParameterTest.
 */
public class StreamParameterTest {

    @Test
    void testGetId() {
        StreamParameter streamParameter = new StreamParameter();
        int expected = 0;
        streamParameter.setId(expected);

        int actual = streamParameter.getId();

        assertEquals(expected, actual);
    }

    @Test
    void testGetParameter() {
        StreamParameter streamParameter = new StreamParameter();
        String expected = "test parameter";
        streamParameter.setParameter(expected);

        String actual = streamParameter.getParameter();

        assertEquals(expected, actual);
    }

    @Test
    void testGetParameterCode() {
        StreamParameter streamParameter = new StreamParameter();
        String expected = "test parameterCode";
        streamParameter.setParameterCode(expected);

        String actual = streamParameter.getParameterCode();

        assertEquals(expected, actual);
    }

    @Test
    void testGetUnit() {
        StreamParameter streamParameter = new StreamParameter();
        String expected = "grams";
        streamParameter.setUnit(expected);

        String actual = streamParameter.getUnit();

        assertEquals(expected, actual);
    }

    @Test
    void testGetAverage() {
        StreamParameter streamParameter = new StreamParameter();
        BigDecimal expected = new BigDecimal("3.14");
        streamParameter.setAverage(expected);

        BigDecimal actual = streamParameter.getAverage();

        assertEquals(expected, actual);
    }
}