package com.example.waterwise.controllers;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.waterwise.lakes.LakesService;
import com.example.waterwise.lakes.models.Lake;
import com.example.waterwise.lakes.models.LakePhProjection;
import com.example.waterwise.lakes.models.LakeDOCProjection;
import com.example.waterwise.lakes.models.LakeDICProjection;

@RestController
@RequestMapping(path = "/api/lakes")
public class LakeController {

    private LakesService lakesService;

    @Autowired
    LakeController(LakesService lakesService) {
        this.lakesService = lakesService;
    }

    @GetMapping("")
    public Iterable<Lake> allLakes() {
        return lakesService.allLakes();
    }

    @GetMapping("/{id}")
    public Lake getLakeById(@PathVariable Integer id) {
        return lakesService.getLakeByID(id);
    }

    @GetMapping("/{id}/conductance")
    public ResponseEntity<Float> getConductance(@PathVariable Integer id) {
        Float conductance = lakesService.getConductance(id);
        if (conductance == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(conductance);
    }

    @GetMapping("/conductance")
    public ResponseEntity<List<Lake>> getAllLakesConductance() {
        List<Lake> lakes = StreamSupport.stream(
            lakesService.allLakes().spliterator(), false)
                .collect(Collectors.toList());
        // Log the response
        lakes.forEach(lake -> System.out.println(
            "Lake: " + lake.getName() + ", Conductance: " + lake.getConductance() 
            + ", Sample Date: " + lake.getSampleDate()));
        return ResponseEntity.ok(lakes);
    }

    @GetMapping("/ph")
    public List<LakePhProjection> getLakePh() {
        return lakesService.getLakePh();
    }

    @GetMapping("/doc")
    public List<LakeDOCProjection> getLakeDOC() {
        return lakesService.getLakeDOC();
    }

    @GetMapping("/dic")
    public List<LakeDICProjection> getLakeDIC() {
        return lakesService.getLakeDIC();
    }
}
