package com.example.waterwise.lakes.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
import jakarta.persistence.Column;

@Entity // This tells Hibernate to make a table out of this class
public class Lake {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private String sampleDate;

    private Float chloride;

    private Integer tn;

    private Float pH;

    private Float conductance;

    private Float doc;

    private Float dic;

    @Column(name = "last_updated")
    private LocalDateTime lastUpdate;

    public Lake() {

    }

    public Lake(Integer id, String name, String sampleDate, Float chloride,
                 Integer tn, Float conductance, LocalDateTime lastUpdate) {
        this.id = id;
        this.name = name;
        this.sampleDate = sampleDate;
        this.chloride = chloride;
        this.tn = tn;
        this.conductance = conductance;
        this.lastUpdate = lastUpdate;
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

    public Float getChloride() {
        return chloride;
    }

    public void setChloride(Float chloride) {
        this.chloride = chloride;
    }

    public Integer getTn() {
        return tn;
    }

    public void setTn(Integer tn) {
        this.tn = tn;
    }

    public Float getPH() {
        return pH;
    }

    public void setpH(Float pH) {
        this.pH = pH;
    }

    public Float getConductance() {
        return conductance;
    }

    public void setConductance(Float conductance) {
        this.conductance = conductance;
    }

    public Float getDoc() {
        return doc;
    }

    public void setDoc(Float doc) {
        this.doc = doc;
    }

    public Float getDic() {
        return dic;
    }

    public void setDic(Float dic) {
        this.dic = dic;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

}