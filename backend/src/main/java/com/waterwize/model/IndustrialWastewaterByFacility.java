package com.waterwize.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Represents industrial wastewater data for a specific facility.
 */
@Entity
@Table(name = "Industrial_Wastewater_By_Facility")
public class IndustrialWastewaterByFacility {
    @Id
    private int id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdated;

    private String sector;

    private String worksName;

    private String companyCode;

    private String municipality;

    private String sampleDate;

    private String controlPointName;

    private String controlPointId;

    private String parameterName;

    private String parameterReportedAs;

    private String frequency;

    private String resultStructure;

    private String componentType;

    private BigDecimal value;

    private String unitOfMeasure;

    private String regulation;

    // to add getters and setters
}
