package com.example.waterwise.lakes;

import com.example.waterwise.lakes.models.LakeComment;
import com.example.waterwise.lakes.models.Lake;
import com.example.waterwise.lakes.models.LakePhProjection;
import com.example.waterwise.lakes.models.LakeDOCProjection;
import com.example.waterwise.lakes.models.LakeDICProjection;

import java.util.List;

public interface LakesService {
    Iterable<Lake> allLakes();

    Lake getLakeByID(Integer id);

    Iterable<LakeComment> allLakeComments();

    LakeComment getLakeCommentByID(Integer id);

    Float getConductance(Integer id);

    List<LakePhProjection> getLakePh();

    List<LakeDOCProjection> getLakeDOC();

    List<LakeDICProjection> getLakeDIC();
}
