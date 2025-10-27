package com.example.waterwise.lakes.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDateTime;

public class LakeCommentTest {

    @Test
    public void testConstructor() {
        LakeComment lakeComment = new LakeComment();
        final LocalDateTime lastUpdate = LocalDateTime.now();

        assertNull(lakeComment.getId());
        assertNull(lakeComment.getName());
        assertNull(lakeComment.getSampleDate());
        assertNull(lakeComment.getParameter());
        assertNull(lakeComment.getValue());
        assertNull(lakeComment.getResultComment());
        assertNull(lakeComment.getLastUpdate());

        lakeComment.setId(1);
        lakeComment.setName("Lake 1");
        lakeComment.setSampleDate("2016-05-06");
        lakeComment.setParameter("parameter");
        lakeComment.setValue("value");
        lakeComment.setResultComment("comment");
        lakeComment.setLastUpdate(lastUpdate);

        assertEquals(lakeComment.getId(), 1);
        assertEquals(lakeComment.getName(), "Lake 1");
        assertEquals(lakeComment.getSampleDate(), "2016-05-06");
        assertEquals(lakeComment.getParameter(), "parameter");
        assertEquals(lakeComment.getValue(), "value");
        assertEquals(lakeComment.getResultComment(), "comment");
        assertEquals(lakeComment.getLastUpdate(), lastUpdate);

        LakeComment lakeComment2 = new LakeComment(1, 
            "Lake 1", "2016-05-06", "parameter", 
            "value", "comment", lastUpdate);
        
        assertEquals(lakeComment2.getId(), 1);
        assertEquals(lakeComment2.getName(), "Lake 1");
        assertEquals(lakeComment2.getSampleDate(), "2016-05-06");
        assertEquals(lakeComment2.getParameter(), "parameter");
        assertEquals(lakeComment2.getValue(), "value");
        assertEquals(lakeComment2.getResultComment(), "comment");
        assertEquals(lakeComment2.getLastUpdate(), lastUpdate);
    }
}
