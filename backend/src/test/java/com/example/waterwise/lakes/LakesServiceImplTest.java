package com.example.waterwise.lakes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.Arrays;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.waterwise.lakes.dao.LakeCommentsDao;
import com.example.waterwise.lakes.dao.LakesDao;
import com.example.waterwise.lakes.models.Lake;
import com.example.waterwise.lakes.models.LakeComment;

public class LakesServiceImplTest {
    @Mock
    private LakesDao lakesDao;

    @Mock
    private LakeCommentsDao lakeCommentsDao;

    @InjectMocks
    private LakesServiceImpl lakesService;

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
    public void testAllLakes() {
        Lake lake1 = new Lake();
        lake1.setName("Lake Superior");
        lake1.setpH(7.5f);
        lake1.setTn(320);
        lake1.setConductance(115.5f);  // Setting conductance

        Lake lake2 = new Lake();
        lake2.setName("Lake Ontario");
        lake2.setpH(7.2f);
        lake2.setTn(320);
        lake2.setConductance(110.3f);  // Setting conductance

        List<Lake> expectedLakes = Arrays.asList(lake1, lake2);
        when(lakesService.allLakes()).thenReturn(expectedLakes);

        Iterable<Lake> result = lakesService.allLakes();

        assertNotNull(result);
        assertEquals(expectedLakes, result);
    }

    @Test
    public void testGetLakeByIdFound() {
        Lake lake = new Lake();
        lake.setId(1);
        lake.setName("Lake Superior");
        lake.setpH(7.5f);
        lake.setTn(350);
        lake.setConductance(115.5f);  // Setting conductance

        when(lakesDao.findById(1)).thenReturn(Optional.of(lake));

        Lake result = lakesService.getLakeByID(1);

        assertEquals(lake, result);
        assertEquals("Lake Superior", result.getName());
        assertEquals(7.5f, result.getPH());
        assertEquals(350, result.getTn());
        assertEquals(115.5f, result.getConductance());  // Asserting conductance
    }

    @Test
    public void testAllLakeComments() {
        LakeComment lakeComment1 = new LakeComment();
        lakeComment1.setName("Lake Superior");
        lakeComment1.setParameter("pH");
        lakeComment1.setResultComment("Sample test was good.");

        LakeComment lakeComment2 = new LakeComment();
        lakeComment2.setName("Lake Ontario");
        lakeComment2.setParameter("Cl");
        lakeComment2.setResultComment("Needs a better value.");

        List<LakeComment> expectedLakeComments = Arrays.asList(lakeComment1, lakeComment2);
        when(lakesService.allLakeComments()).thenReturn(expectedLakeComments);

        Iterable<LakeComment> result = lakesService.allLakeComments();

        assertNotNull(result);
        assertEquals(expectedLakeComments, result);
    }

    @Test
    public void testGetLakeCommentByIdFound() {
        LakeComment lakeComment = new LakeComment();
        lakeComment.setId(1);
        lakeComment.setName("Lake Superior");
        lakeComment.setParameter("pH");
        lakeComment.setResultComment("This is a test remark about the parameter.");

        when(lakeCommentsDao.findById(1)).thenReturn(Optional.of(lakeComment));

        LakeComment result = lakesService.getLakeCommentByID(1);

        assertEquals(lakeComment, result);
        assertEquals("Lake Superior", result.getName());
        assertEquals("pH", result.getParameter());
        assertEquals("This is a test remark about the parameter.", result.getResultComment());
    }
}
