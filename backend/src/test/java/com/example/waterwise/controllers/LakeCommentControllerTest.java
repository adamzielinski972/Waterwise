package com.example.waterwise.controllers;

import com.example.waterwise.lakes.LakesService;
import com.example.waterwise.lakes.models.LakeComment;

import static org.mockito.Mockito.when;
import org.springframework.http.MediaType;
import java.util.List;
import java.util.Arrays;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class LakeCommentControllerTest {
    private MockMvc mockMvc;

    @Mock
    private LakesService lakesService;

    @InjectMocks
    private LakeCommentController lakeCommentController;

    private AutoCloseable closeable;

    @BeforeEach
    public void setUp() {
        closeable = MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(lakeCommentController).build();
    }

    @AfterEach
    public void tearDown() throws Exception {
        closeable.close();
    }

    @Test
    public void testAllLakeComments() throws Exception {
        // Create mock data
        LakeComment comment1 = new LakeComment();
        comment1.setId(1);
        comment1.setName("Lake Superior");
        comment1.setResultComment("Comment");

        LakeComment comment2 = new LakeComment();
        comment2.setId(2);
        comment2.setName("Lake Ontario");
        comment2.setResultComment("Comment 2");

        List<LakeComment> comments = Arrays.asList(comment1, comment2);

        // Mock the lakesService to return the list of LakeComment
        when(lakesService.allLakeComments()).thenReturn(comments);

        // Perform the GET request and verify the response JSON structure
        mockMvc.perform(get("/api/lakeComments")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(
                    "[{'name':'Lake Superior','resultComment':'Comment'}," 
                    + "{'name':'Lake Ontario','resultComment':'Comment 2'}]"));
    }

    @Test
    public void testGetLakeCommentById() throws Exception {
        // Create mock data
        LakeComment comment1 = new LakeComment();
        comment1.setId(1);
        comment1.setName("Lake Superior");
        comment1.setResultComment("Comment");


        // Mock the lakesService to return the LakeComment when ID 1 is requested
        when(lakesService.getLakeCommentByID(1)).thenReturn(comment1);

        // Perform the GET request with the ID and verify the response JSON structure
        mockMvc.perform(get("/api/lakeComments/1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(
                    "{'name':'Lake Superior','resultComment':'Comment'}"));
    }


}
