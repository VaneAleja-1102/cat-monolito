package com.example.zooanimalsapp.controller;

import com.example.zooanimalsapp.model.CatFact;
import com.example.zooanimalsapp.service.CatFactService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CatFactController {

    private final CatFactService catFactService;

    public CatFactController(CatFactService catFactService) {
        this.catFactService = catFactService;
    }

    @GetMapping("/api/random")
    public CatFact getRandomCatFact() {
        return catFactService.getRandomCatFactSync();
    }
}
