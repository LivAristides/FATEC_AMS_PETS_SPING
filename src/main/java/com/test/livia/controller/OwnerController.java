package com.test.livia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.test.livia.dtos.OwnerResponse;
import com.test.livia.services.OwnerService;

@RestController
@RequestMapping("/api/donos")
@CrossOrigin
public class OwnerController {

    @Autowired
    private OwnerService service;

    @GetMapping
    public ResponseEntity<List<OwnerResponse>> getAllOwners() {
        return ResponseEntity.ok(service.getAllOwners());
    }
}
