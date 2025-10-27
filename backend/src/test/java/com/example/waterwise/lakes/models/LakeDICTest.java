package com.example.waterwise.lakes.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;

public class LakeDICTest {
    @Test
    public void testConstructor() {
        LakeDIC lakeDic = new LakeDIC();

        assertNull(lakeDic.getId());
        assertNull(lakeDic.getName());
        assertNull(lakeDic.getDic());
        assertNull(lakeDic.getSampleDate());

        lakeDic.setId(1);
        lakeDic.setName("Lake 1");
        lakeDic.setDic(7.5f);
        lakeDic.setSampleDate("2016-06-05");

        assertEquals(lakeDic.getId(), 1);
        assertEquals(lakeDic.getName(), "Lake 1");
        assertEquals(lakeDic.getDic(), 7.5f);
        assertEquals(lakeDic.getSampleDate(), "2016-06-05");

        LakeDIC lakeDic2 = new LakeDIC(1, "Lake 1", 7.5f, "2016-06-05");

        assertEquals(lakeDic2.getId(), 1);
        assertEquals(lakeDic2.getName(), "Lake 1");
        assertEquals(lakeDic2.getDic(), 7.5f);
        assertEquals(lakeDic2.getSampleDate(), "2016-06-05");

    }
}
