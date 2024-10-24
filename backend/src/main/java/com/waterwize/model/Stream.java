package com.waterwize.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.time.Year;
import java.util.Date;

/**
 * Represents a stream and its location.
 */
@Entity
@Table(name = "stream")
public class Stream {

    @Id
    private int id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdated;

    private String station;

    private String name;

    private float latitude;

    private float longitude;

    private String locationDescription;

    private Year firstRecord;

    private Year lastRecord;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(Date lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getLatitude() {
        return latitude;
    }

    public void setLatitude(float latitude) {
        this.latitude = latitude;
    }

    public float getLongitude() {
        return longitude;
    }

    public void setLongitude(float longitude) {
        this.longitude = longitude;
    }

    public String getLocationDescription() {
        return locationDescription;
    }

    public void setLocationDescription(String locationDescription) {
        this.locationDescription = locationDescription;
    }

    public Year getFirstRecord() {
        return firstRecord;
    }

    public void setFirstRecord(Year firstRecord) {
        this.firstRecord = firstRecord;
    }

    public Year getLastRecord() {
        return lastRecord;
    }

    public void setLastRecord(Year lastRecord) {
        this.lastRecord = lastRecord;
    }

}
