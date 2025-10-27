package com.example.waterwise.lakes.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class LakeDOC {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private String sampleDate;

    private Float doc;

    public LakeDOC() {

    }

    public LakeDOC(Integer id, String name, Float doc, String sampleDate) {
        this.id = id;
        this.name = name;
        this.doc = doc;
        this.sampleDate = sampleDate;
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

    public Float getDoc() {
        return doc;
    }

    public void setDoc(Float doc) {
        this.doc = doc;
    }
}
