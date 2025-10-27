package com.example.waterwise.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.waterwise.lakes.LakesService;
import com.example.waterwise.lakes.models.LakeComment;

@RestController
@RequestMapping(path = "/api/lakeComments")
public class LakeCommentController {
    
    private LakesService lakesService;

    @Autowired
    LakeCommentController(LakesService lakesService) {
        this.lakesService = lakesService;
    }

    @GetMapping("")
    public Iterable<LakeComment> allLakeComments() {
        return lakesService.allLakeComments();
    }

    @GetMapping("/{id}")
    public LakeComment getLakeCommentById(@PathVariable Integer id) {
        return lakesService.getLakeCommentByID(id);
    }

}
