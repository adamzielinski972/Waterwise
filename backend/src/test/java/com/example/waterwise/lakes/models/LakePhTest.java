package com.example.waterwise.lakes.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LakePhTest {
    @Test
    public void testConstructor() {
        LakePh lakePh = new LakePh();

        assertNull(lakePh.getId());
        assertNull(lakePh.getName());
        assertNull(lakePh.getSampleDate());
        assertNull(lakePh.getPh());

        lakePh.setId(1);
        lakePh.setName("Lake 1");
        lakePh.setSampleDate("2016-05-06");
        lakePh.setpH(7.5f);

        assertEquals(lakePh.getId(), 1);
        assertEquals(lakePh.getName(), "Lake 1");
        assertEquals(lakePh.getSampleDate(), "2016-05-06");
        assertEquals(lakePh.getPh(), 7.5f);

        LakePh lakePh2 = new LakePh(2, "Lake 2", "2017-06-06", 7.5f);
        
        assertEquals(lakePh2.getId(), 2);
        assertEquals(lakePh2.getName(), "Lake 2");
        assertEquals(lakePh2.getSampleDate(), "2017-06-06");
        assertEquals(lakePh2.getPh(), 7.5f);
    }
}
