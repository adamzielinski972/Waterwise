package com.example.waterwise.lakes.dao;

import com.example.waterwise.lakes.models.LakeComment;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface LakeCommentsDao extends CrudRepository<LakeComment, Integer> {

    @Query("SELECT COUNT(*) FROM LakeComment")
    Integer getCount();

}
