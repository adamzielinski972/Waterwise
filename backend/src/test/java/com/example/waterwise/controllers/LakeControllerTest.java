package com.example.waterwise.controllers;

import com.example.waterwise.lakes.LakesService;
import com.example.waterwise.lakes.models.Lake;
import com.example.waterwise.lakes.models.LakePhProjection;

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

class LakeControllerTest {

    private MockMvc mockMvc;

    @Mock
    private LakesService lakesService;

    @InjectMocks
    private LakeController lakeController;

    private AutoCloseable closeable;

    @BeforeEach
    public void setUp() {
        closeable = MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(lakeController).build();
    }

    @AfterEach
    public void tearDown() throws Exception {
        closeable.close();
    }

    @Test
    void testAllLakes() throws Exception {
        Lake lake1 = new Lake();
        lake1.setName("Lake Superior");
        lake1.setpH(7.5f);
        lake1.setTn(350);
        lake1.setConductance(120.5f);

        Lake lake2 = new Lake();
        lake2.setName("Lake Ontario");
        lake2.setpH(7.2f);
        lake2.setTn(320);
        lake2.setConductance(98.3f);

        List<Lake> lakes = Arrays.asList(lake1, lake2);

        when(lakesService.allLakes()).thenReturn(lakes);

        mockMvc.perform(get("/api/lakes/")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(
                    "[{'name':'Lake Superior','ph':7.5,'tn':350,'conductance':120.5}," 
                    + "{'name':'Lake Ontario','ph':7.2,'tn':320,'conductance':98.3}]"));
    }

    @Test
    void testGetLakeById() throws Exception {
        Lake lake = new Lake();
        lake.setId(1);
        lake.setName("Lake Superior");
        lake.setpH(7.5f);
        lake.setTn(350);
        lake.setConductance(120.5f);

        when(lakesService.getLakeByID(1)).thenReturn(lake);

        mockMvc.perform(get("/api/lakes/1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(
                    "{'id':1,'name':'Lake Superior','ph':7.5,'tn':350,'conductance':120.5}"));
    }

    @Test
    void testgetAllLakesConductance() throws Exception {
        // Create mock data
        Lake lake1 = new Lake();
        lake1.setId(1);
        lake1.setName("Lake Superior");
        lake1.setpH(7.5f);
        lake1.setTn(350);
        lake1.setConductance(120.5f);

        Lake lake2 = new Lake();
        lake2.setId(1);
        lake2.setName("Lake Ontario");
        lake2.setpH(7.2f);
        lake2.setTn(320);
        lake2.setConductance(98.3f);

        List<Lake> lakes = Arrays.asList(lake1, lake2);

        when(lakesService.allLakes()).thenReturn(lakes);

        mockMvc.perform(get("/api/lakes/conductance")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(
                    "[{'name':'Lake Superior','ph':7.5,'tn':350,'conductance':120.5}," 
                    + "{'name':'Lake Ontario','ph':7.2,'tn':320,'conductance':98.3}]"));
    }

    @Test
    void testGetLakePh() throws Exception {
        LakePhProjection lake1 = new LakePhProjection() {
            @Override
            public String getName() {
                return "Lake Superior";
            }
            @Override
            public Float getPh() {
                return 7.5f;
            }
            @Override
            public String getSampleDate() {
                return "2016-05-02";
            }
            @Override
            public int getId() {
                return 1;
            }
        };
        LakePhProjection lake2 = new LakePhProjection() {
            @Override
            public String getName() {
                return "Lake Ontario";
            }
            @Override
            public Float getPh() {
                return 7.2f;
            }
            @Override
            public String getSampleDate() {
                return "2015-05-02";
            }
            @Override
            public int getId() {
                return 2;
            }
        };

        List<LakePhProjection> lakePhList = Arrays.asList(lake1, lake2);
        when(lakesService.getLakePh()).thenReturn(lakePhList);
        mockMvc.perform(get("/api/lakes/ph")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(
                    "[{\"name\":\"Lake Superior\",\"ph\":7.5}," 
                    + "{\"name\":\"Lake Ontario\",\"ph\":7.2}]"));
    }
}
