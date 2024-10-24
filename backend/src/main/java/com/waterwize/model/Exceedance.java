package com.waterwize.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Represents some contaminant exceedance.
 */
@Entity
@Table(name = "exceedance")
public class Exceedance {


    @Id
    private int id;

    private int siteId;

    private String exceedanceType;

    private Date startDate;

    private Date endDate;

    private String contaminant;

    private BigDecimal contaminantLimit;

    private String contaminantUnit;

    private String limitFrequency;

    private int numberOfExceedances;

    private BigDecimal quantityMinimum;

    private BigDecimal quantityMaximum;

    private String internalAction;

    private String externalAction;

    private String airDispersionModeling;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSiteId() {
        return siteId;
    }

    public void setSiteId(int siteId) {
        this.siteId = siteId;
    }

    public String getExceedanceType() {
        return exceedanceType;
    }

    public void setExceedanceType(String exceedanceType) {
        this.exceedanceType = exceedanceType;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getContaminant() {
        return contaminant;
    }

    public void setContaminant(String contaminant) {
        this.contaminant = contaminant;
    }

    public BigDecimal getContaminantLimit() {
        return contaminantLimit;
    }

    public void setContaminantLimit(BigDecimal contaminantLimit) {
        this.contaminantLimit = contaminantLimit;
    }

    public String getContaminantUnit() {
        return contaminantUnit;
    }

    public void setContaminantUnit(String contaminantUnit) {
        this.contaminantUnit = contaminantUnit;
    }

    public String getLimitFrequency() {
        return limitFrequency;
    }

    public void setLimitFrequency(String limitFrequency) {
        this.limitFrequency = limitFrequency;
    }

    public int getNumberOfExceedances() {
        return numberOfExceedances;
    }

    public void setNumberOfExceedances(int numberOfExceedances) {
        this.numberOfExceedances = numberOfExceedances;
    }

    public BigDecimal getQuantityMinimum() {
        return quantityMinimum;
    }

    public void setQuantityMinimum(BigDecimal quantityMinimum) {
        this.quantityMinimum = quantityMinimum;
    }

    public BigDecimal getQuantityMaximum() {
        return quantityMaximum;
    }

    public void setQuantityMaximum(BigDecimal quantityMaximum) {
        this.quantityMaximum = quantityMaximum;
    }

    public String getInternalAction() {
        return internalAction;
    }

    public void setInternalAction(String internalAction) {
        this.internalAction = internalAction;
    }

    public String getExternalAction() {
        return externalAction;
    }

    public void setExternalAction(String externalAction) {
        this.externalAction = externalAction;
    }

    public String getAirDispersionModeling() {
        return airDispersionModeling;
    }

    public void setAirDispersionModeling(String airDispersionModeling) {
        this.airDispersionModeling = airDispersionModeling;
    }

}