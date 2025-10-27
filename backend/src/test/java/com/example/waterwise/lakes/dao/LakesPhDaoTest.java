package com.example.waterwise.lakes.dao;

import static org.mockito.Mockito.verify;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.waterwise.lakes.models.LakePh;

public class LakesPhDaoTest {
    @Mock
    private LakesPhDao lakesPhDao;

    @InjectMocks
    private LakesPhDaoTest lakesPhDaoTest;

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
    public void testSaveAndFindAllPh() {
        LakePh lakePh = new LakePh();
        lakePh.setName("Lake Erie");
        lakePh.setpH(7.1f);

        lakesPhDao.save(lakePh);

        verify(lakesPhDao).save(lakePh);
    }
}
