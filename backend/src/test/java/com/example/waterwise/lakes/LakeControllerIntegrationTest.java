package com.example.waterwise.lakes;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.ActiveProfiles;

import com.example.waterwise.lakes.models.Lake;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles({"test"})  // Use the 'test' profile by default (for H2 in-memory DB)
public class LakeControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LakesService lakesService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetLakeById() throws Exception {
        // Set up the mock Lake data
        Lake lake = new Lake();
        lake.setId(1);
        lake.setName("Lake Michigan");
        lake.setSampleDate("2024-11-05");
        lake.setChloride(7.5f);
        lake.setTn(320);
        lake.setConductance(115.5f);

        // Mock the LakesService to return the lake by ID
        when(lakesService.getLakeByID(1)).thenReturn(lake);

        // Perform a GET request to retrieve the lake by ID
        mockMvc.perform(get("/api/lakes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Lake Michigan"))
                .andExpect(jsonPath("$.sampleDate").value("2024-11-05"))
                .andExpect(jsonPath("$.chloride").value(7.5))
                .andExpect(jsonPath("$.tn").value(320))
                .andExpect(jsonPath("$.conductance").value(115.5));
    }

    @Test
    public void testGetAllLakes() throws Exception {
        Lake lake1 = new Lake();
        lake1.setName("Lake Superior");

        Lake lake2 = new Lake();
        lake2.setName("Lake Ontario");

        // Mock the LakesService to return the list of lakes
        when(lakesService.allLakes()).thenReturn(Arrays.asList(lake1, lake2));

        mockMvc.perform(get("/api/lakes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Lake Superior"))
                .andExpect(jsonPath("$[1].name").value("Lake Ontario"));
    }

    @Test
    public void testGetAllLakesConductance() throws Exception {
        Lake lake1 = new Lake();
        lake1.setName("Lake Superior");
        lake1.setConductance(115.5f);

        Lake lake2 = new Lake();
        lake2.setName("Lake Ontario");
        lake2.setConductance(120.0f);

        // Mock the service to return the list of lakes with conductance
        when(lakesService.allLakes()).thenReturn(Arrays.asList(lake1, lake2));

        mockMvc.perform(get("/api/lakes/conductance"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].conductance").value(115.5))
                .andExpect(jsonPath("$[1].conductance").value(120.0));
    }

    @Test
    public void testGetLakePh() throws Exception {
        // Set up the mock Lake data
        Lake lake = new Lake();
        lake.setId(1);
        lake.setName("Lake Michigan");
        lake.setSampleDate("2024-11-05");
        lake.setChloride(7.5f);
        lake.setTn(320);
        lake.setpH(7.2f); // Focus on pH value here
        lake.setConductance(115.5f);

        // Mock the LakesService to return the lake by ID
        when(lakesService.getLakeByID(1)).thenReturn(lake);

        // Perform a GET request to retrieve the lake by ID
        mockMvc.perform(get("/api/lakes/1"))
                .andExpect(status().isOk()) // Expect HTTP 200 OK
                .andExpect(jsonPath("$.ph").value(7.2)); // Check that the pH is 7.2
    }

    @Test
    public void testGetLakeConductance() throws Exception {
        // Set up the mock Lake data
        Lake lake = new Lake();
        lake.setId(1);
        lake.setName("Lake Michigan");
        lake.setSampleDate("2024-11-05");
        lake.setChloride(7.5f);
        lake.setTn(320);
        lake.setpH(7.2f); // You can still set other fields
        lake.setConductance(115.5f); // Focus on conductance value here

        // Mock the LakesService to return the lake by ID
        when(lakesService.getLakeByID(1)).thenReturn(lake);

        // Perform a GET request to retrieve the lake by ID
        mockMvc.perform(get("/api/lakes/1"))
                .andExpect(status().isOk()) // Expect HTTP 200 OK
                .andExpect(jsonPath("$.conductance").value(115.5));
    }
}
