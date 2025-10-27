package com.example.waterwise.lakes.dao;

import com.example.waterwise.lakes.models.LakeDOC;
import com.example.waterwise.lakes.models.LakeDOCProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LakesDOCDao extends JpaRepository<LakeDOC, Integer> {

    @Query("SELECT l.id AS id, l.name AS name, "
        + "l.sampleDate AS sampleDate, l.doc AS doc " + "FROM Lake l")
    List<LakeDOCProjection> findAllProjectedBy();
}
