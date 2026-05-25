package com.example.tripease.controller;

import com.example.tripease.dto.request.CabRequest;
import com.example.tripease.dto.response.CabResponse;
import com.example.tripease.service.CabService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cab")
public class CabController {

    @Autowired
    CabService cabService;

    @PostMapping("/register/driver/{driverId}")
    public ResponseEntity<CabResponse> registerCab(@RequestBody CabRequest cabRequest,
                                                  @PathVariable("driverId") int driverId) {
        CabResponse cabResponse = cabService.registerCab(cabRequest, driverId);
        return new ResponseEntity<>(cabResponse, HttpStatus.CREATED);
    }

    @GetMapping("/get/{cabId}")
    public ResponseEntity<CabResponse> registerCab(@PathVariable("cabId") int cabId) {
        CabResponse cabResponse = cabService.getCab(cabId);
        return new ResponseEntity<>(cabResponse, HttpStatus.OK);
    }
}
