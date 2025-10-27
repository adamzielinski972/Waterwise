package com.example.waterwise.lakes.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;

public class LakeDOCTest {
    @Test
    public void testConstructor() {
        LakeDOC lakeDoc = new LakeDOC();

        assertNull(lakeDoc.getId());
        assertNull(lakeDoc.getName());
        assertNull(lakeDoc.getDoc());
        assertNull(lakeDoc.getSampleDate());

        lakeDoc.setId(1);
        lakeDoc.setName("Lake 1");
        lakeDoc.setDoc(7.5f);
        lakeDoc.setSampleDate("2016-06-05");

        assertEquals(lakeDoc.getId(), 1);
        assertEquals(lakeDoc.getName(), "Lake 1");
        assertEquals(lakeDoc.getDoc(), 7.5f);
        assertEquals(lakeDoc.getSampleDate(), "2016-06-05");

        LakeDOC lakeDoc2 = new LakeDOC(1, "Lake 1", 7.5f, "2016-06-05");

        assertEquals(lakeDoc2.getId(), 1);
        assertEquals(lakeDoc2.getName(), "Lake 1");
        assertEquals(lakeDoc2.getDoc(), 7.5f);
        assertEquals(lakeDoc2.getSampleDate(), "2016-06-05");

    }
}
