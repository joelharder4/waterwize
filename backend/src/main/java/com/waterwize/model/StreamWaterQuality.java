package com.waterwize.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.util.Date;

/**
 * Represents stream water quality data.
 * This entity maps to the "Stream_Water_Quality" table in the database.
 */
@Entity
@Table(name = "Stream_Water_Quality")
public class StreamWaterQuality {
    @Id
    private int id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdated;

    private String station;

    private String parm;

    private String parmDescription;

    private int year;

    @Temporal(TemporalType.DATE)
    private Date dateYyyyMmDd;

    @Temporal(TemporalType.TIME)
    private Date timeHhMm;

    private String fieldNo;

    private String remarkCode;

    private String result;

    private String valuqualifi;

    private String units;

    private String analmethod;

    // add getters and setters
}
