package com.example.waterwise.lakes.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class LakeDIC {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private String sampleDate;

    private Float dic;

    public LakeDIC() {

    }

    public LakeDIC(Integer id, String name, Float dic, String sampleDate) {
        this.id = id;
        this.name = name;
        this.dic = dic;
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

    public Float getDic() {
        return dic;
    }

    public void setDic(Float dic) {
        this.dic = dic;
    }
}
