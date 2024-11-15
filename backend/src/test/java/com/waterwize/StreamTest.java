package com.waterwize.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Year;
import java.util.Date;
import org.junit.jupiter.api.Test;

/**
 * Stream model Test.
 */
public class StreamTest {

    @Test
    public void testGetSetId() {
        Stream stream = new Stream();
        int id = 2;
        stream.setId(id);
        assertEquals(id, stream.getId());
    }

    @Test
    public void testGetSetLastUpdate() {
        Stream stream = new Stream();
        Date lastUpdated = new Date();
        stream.setLastUpdated(lastUpdated);
        assertEquals(lastUpdated, stream.getLastUpdated());
    }

    @Test
    public void testGetSetStation() {
        Stream stream = new Stream();
        String station = "Station Name";
        stream.setStation(station);
        assertEquals(station, stream.getStation());
    }

    @Test
    public void testGetSetName() {
        Stream stream = new Stream();
        String name = "Stream Name";
        stream.setName(name);
        assertEquals(name, stream.getName());
    }

    @Test
    public void testGetSetLatitude() {
        Stream stream = new Stream();
        float latitude = 1.0f;
        stream.setLatitude(latitude);
        assertEquals(latitude, stream.getLatitude());
    }

    @Test
    public void testGetSetLongitude() {
        Stream stream = new Stream();
        float longitude = 1.0f;
        stream.setLongitude(longitude);
        assertEquals(longitude, stream.getLongitude());
    }

    @Test
    public void testGetSetLocationDescription() {
        Stream stream = new Stream();
        String locationDescription = "Location Description";
        stream.setLocationDescription(locationDescription);
        assertEquals(locationDescription, stream.getLocationDescription());
    }

    @Test
    public void testGetSetFirstRecord() {
        Stream stream = new Stream();
        Year firstRecord = Year.of(1969);
        stream.setFirstRecord(firstRecord);
        assertEquals(firstRecord, stream.getFirstRecord());
    }

    @Test
    public void testGetSetLastRecord() {
        Stream stream = new Stream();
        Year lastRecord = Year.of(2003);
        stream.setLastRecord(lastRecord);
        assertEquals(lastRecord, stream.getLastRecord());
    }
}