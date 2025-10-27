package com.example.waterwise.lakes.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDateTime;

public class LakeTest {

    @Test
    public void testConstructor() {
        Lake lake =  new Lake();
        final LocalDateTime lastUpdate = LocalDateTime.now();

        assertNull(lake.getId());
        assertNull(lake.getName());
        assertNull(lake.getSampleDate());
        assertNull(lake.getChloride());
        assertNull(lake.getTn());
        assertNull(lake.getConductance());
        assertNull(lake.getLastUpdate());

        lake.setId(1);
        lake.setName("Lake 1");
        lake.setSampleDate("2016-05-06");
        lake.setChloride(7.5f);
        lake.setTn(10);
        lake.setConductance(300.5f);
        lake.setLastUpdate(lastUpdate);

        assertEquals(lake.getId(), 1);
        assertEquals(lake.getName(), "Lake 1");
        assertEquals(lake.getSampleDate(), "2016-05-06");
        assertEquals(lake.getChloride(), 7.5f);
        assertEquals(lake.getTn(), 10);
        assertEquals(lake.getConductance(), 300.5f);
        assertEquals(lake.getLastUpdate(), lastUpdate);

        Lake lake2 =  new Lake(1, "Lake 1", "2016-05-06", 7.5f, 10, 300.5f, lastUpdate);

        assertEquals(lake2.getId(), 1);
        assertEquals(lake2.getName(), "Lake 1");
        assertEquals(lake2.getSampleDate(), "2016-05-06");
        assertEquals(lake2.getChloride(), 7.5f);
        assertEquals(lake2.getTn(), 10);
        assertEquals(lake2.getConductance(), 300.5f);
        assertEquals(lake2.getLastUpdate(), lastUpdate);
    }
}
