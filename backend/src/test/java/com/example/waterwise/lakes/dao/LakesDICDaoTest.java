package com.example.waterwise.lakes.dao;

import static org.mockito.Mockito.verify;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.waterwise.lakes.models.LakeDIC;

public class LakesDICDaoTest {
    @Mock
    private LakesDICDao lakesDICDao;

    @InjectMocks
    private LakesDICDaoTest lakesDICDaoTest;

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
    public void testSaveAndFindAllDIC() {
        LakeDIC lakeDIC = new LakeDIC();
        lakeDIC.setName("Lake Erie");
        lakeDIC.setDic(2.3f);

        lakesDICDao.save(lakeDIC);

        verify(lakesDICDao).save(lakeDIC);
    }
}
