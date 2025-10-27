package com.example.waterwise.lakes.dao;

import com.example.waterwise.lakes.models.LakeDIC;
import com.example.waterwise.lakes.models.LakeDICProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LakesDICDao extends JpaRepository<LakeDIC, Integer> {

    @Query("SELECT l.id AS id, l.name AS name, "
        + "l.sampleDate AS sampleDate, l.dic AS dic " + "FROM Lake l")
    List<LakeDICProjection> findAllProjectedBy();
}
