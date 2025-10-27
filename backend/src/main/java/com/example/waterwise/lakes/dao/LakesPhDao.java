package com.example.waterwise.lakes.dao;

import com.example.waterwise.lakes.models.LakePh;
import com.example.waterwise.lakes.models.LakePhProjection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LakesPhDao extends JpaRepository<LakePh, Integer> {

    @Query("SELECT l.id AS id, l.name AS name, "
        + "l.sampleDate AS sampleDate, l.pH AS ph " + "FROM Lake l")
    List<LakePhProjection> findAllProjectedBy();
}
