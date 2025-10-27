package com.example.waterwise.lakes.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class LakePh {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private String sampleDate;

    private Float ph;

    public LakePh() {

    }

    public LakePh(Integer id, String name, String sampleDate, Float ph) {
        this.id = id;
        this.name = name;
        this.sampleDate = sampleDate;
        this.ph = ph;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSampleDate() {
        return sampleDate;
    }

    public void setSampleDate(String sampleDate) {
        this.sampleDate = sampleDate;
    }

    public Float getPh() {
        return ph;
    }

    public void setpH(Float ph) {
        this.ph = ph;
    }
}
