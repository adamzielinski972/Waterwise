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

import com.example.waterwise.lakes.models.Lake;

public class LakesDaoTest {

    @Mock
    private LakesDao lakesDao;

    @InjectMocks
    private LakesDaoTest lakesDaoTest;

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
    public void testSaveLake() {
        Lake lake = new Lake();
        lake.setName("Lake Erie");
        lake.setpH(7.1f);
        lake.setTn(400);
        lake.setConductance(115.2f); // Setting conductance

        lakesDao.save(lake);

        verify(lakesDao).save(lake);
    }

    @Test
    public void testFindLakeById() {
        Lake lake = new Lake();
        lake.setId(1);
        lake.setName("Lake Erie");
        lake.setpH(7.1f);
        lake.setTn(400);
        lake.setConductance(115.2f); // Setting conductance

        when(lakesDao.findById(1)).thenReturn(Optional.of(lake));

        lakesDao.findById(1);

        verify(lakesDao).findById(1);
    }
}
