package com.example.waterwise.lakes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.waterwise.lakes.dao.LakeCommentsDao;
import com.example.waterwise.lakes.dao.LakesDao;
import com.example.waterwise.lakes.dao.LakesPhDao;
import com.example.waterwise.lakes.dao.LakesDOCDao;
import com.example.waterwise.lakes.dao.LakesDICDao;
import com.example.waterwise.lakes.models.Lake;
import com.example.waterwise.lakes.models.LakeComment;
import com.example.waterwise.lakes.models.LakePhProjection;
import com.example.waterwise.lakes.models.LakeDOCProjection;
import com.example.waterwise.lakes.models.LakeDICProjection;

import java.util.List;

@Service
public class LakesServiceImpl implements LakesService {
    @Autowired
    private LakesDao lakesDao;

    @Autowired
    private LakeCommentsDao lakeCommentsDao;

    @Autowired
    private LakesPhDao lakesPhDao;

    @Autowired
    private LakesDOCDao lakesDOCDao;

    @Autowired
    private LakesDICDao lakesDICDao;

    @Override
    public Iterable<Lake> allLakes() {
        return lakesDao.findAll();
    }

    @Override
    public Lake getLakeByID(Integer id) {
        return lakesDao.findById(id).get();
    }

    @Override
    public Iterable<LakeComment> allLakeComments() {
        return lakeCommentsDao.findAll();
    }

    @Override
    public LakeComment getLakeCommentByID(Integer id) {
        return lakeCommentsDao.findById(id).get();
    }

    @Override
    public Float getConductance(Integer id) {
        Lake lake = lakesDao.findById(id).get();
        return lake.getConductance();
    }

    @Override
    public List<LakePhProjection> getLakePh() {
        return lakesPhDao.findAllProjectedBy();
    }

    @Override
    public List<LakeDOCProjection> getLakeDOC() {
        return lakesDOCDao.findAllProjectedBy();
    }

    @Override
    public List<LakeDICProjection> getLakeDIC() {
        return lakesDICDao.findAllProjectedBy();
    }

}
