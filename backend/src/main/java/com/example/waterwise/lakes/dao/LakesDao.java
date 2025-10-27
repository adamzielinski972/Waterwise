package com.example.waterwise.lakes.dao;

import com.example.waterwise.lakes.models.Lake;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface LakesDao extends CrudRepository<Lake, Integer> {

    @Query("SELECT COUNT(*) FROM Lake")
    Integer getCount();
}
