package com.waterwize.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Represents some contaminant data.
 */
@Entity
@Table(name = "contaminant")
public class Contaminant {

    @Id
    private int id;

    private String contaminant;

    private String unit;

    private BigDecimal averageMinimum;

    private BigDecimal averageMaximum;

    private BigDecimal contaminantLimit;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContaminant() {
        return contaminant;
    }

    public void setContaminant(String contaminant) {
        this.contaminant = contaminant;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getAverageMinimum() {
        return averageMinimum;
    }

    public void setAverageMinimum(BigDecimal averageMinimum) {
        this.averageMinimum = averageMinimum;
    }

    public BigDecimal getAverageMaximum() {
        return averageMaximum;
    }

    public void setAverageMaximum(BigDecimal averageMaximum) {
        this.averageMaximum = averageMaximum;
    }

    public BigDecimal getContaminantLimit() {
        return contaminantLimit;
    }

    public void setContaminantLimit(BigDecimal contaminantLimit) {
        this.contaminantLimit = contaminantLimit;
    }

}
