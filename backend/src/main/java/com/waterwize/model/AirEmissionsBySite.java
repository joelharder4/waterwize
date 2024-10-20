package com.waterwize.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Represents air emissions data for a specific site.
 */
@Entity
@Table(name = "Air_Emissions_By_Site")
public class AirEmissionsBySite {
    @Id
    private int id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdated;

    private String facilityOwner;

    private String siteAddress;

    private String siteMunicipality;

    private String sector;

    private String district;

    private String contaminant;

    private String typeOfExceedance;

    private Date exceedanceStartDate;

    private Date exceedanceEndDate;

    private BigDecimal contaminantLimit;

    private String contaminantUnit;

    private String limitFrequency;

    private int noOfExceedances;

    private BigDecimal quantityMinimum;

    private BigDecimal quantityMaximum;

    private String facilityAction;

    private String ministryAction;

    private String airDispersionModeling;

    // to add getters and setters
}
