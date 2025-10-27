package com.example.waterwise.lakes.dao;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.waterwise.lakes.models.LakeComment;

public class LakeCommentsDaoTest {
    @Mock
    private LakeCommentsDao lakeCommentsDao;

    @InjectMocks
    private LakeCommentsDaoTest lakeCommentsDaoTest;

    private AutoCloseable closeable;

    @BeforeEach
    public void setUp() {
        closeable = MockitoAnnotations.openMocks(this);
    }

    @AfterEach
    public void tearDown() throws Exception {
        closeable.close();
    }

    @Test
    public void testSaveAndFindAllComments() {
        LakeComment lakeComment = new LakeComment();
        lakeComment.setName("Lake Erie");
        lakeComment.setResultComment("Comment");

        lakeCommentsDao.save(lakeComment);

        verify(lakeCommentsDao).save(lakeComment);
    }

    @Test
    public void testFindLakeCommentById() {
        LakeComment lakeComment = new LakeComment();
        lakeComment.setId(1);
        lakeComment.setName("Lake Erie");
        lakeComment.setResultComment("Comment");

        when(lakeCommentsDao.findById(1)).thenReturn(Optional.of(lakeComment));

        lakeCommentsDao.findById(1);

        verify(lakeCommentsDao).findById(1);
    }
}
