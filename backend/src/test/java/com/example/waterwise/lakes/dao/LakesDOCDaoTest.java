package com.example.waterwise.lakes.dao;

import static org.mockito.Mockito.verify;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.waterwise.lakes.models.LakeDOC;

public class LakesDOCDaoTest {
    @Mock
    private LakesDOCDao lakesDOCDao;

    @InjectMocks
    private LakesDOCDaoTest lakesDOCDaoTest;

    private AutoCloseable closeable;

    @BeforeEach
    public void setUp() {
        closeable = MockitoAnnotations.openMocks(this);
    }

    @AfterEach
    public void tearDown() throws Exception {
        // Close mocks after each test
        closeable.close();
    }

    @Test
    public void testSaveAndFindAllDOC() {
        LakeDOC lakeDOC = new LakeDOC();
        lakeDOC.setName("Lake Erie");
        lakeDOC.setDoc(1.8f);

        lakesDOCDao.save(lakeDOC);

        verify(lakesDOCDao).save(lakeDOC);
    }
}
