package com.example.tripease.controller;

import com.example.tripease.dto.request.DriverRequest;
import com.example.tripease.dto.response.DriverResponse;
import com.example.tripease.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/driver")
public class DriverController {
    @Autowired
    DriverService driverService;

    @PostMapping("/add")
    public ResponseEntity<DriverResponse> addDriver(@RequestBody DriverRequest driverRequest) {
        DriverResponse driverResponse = driverService.addDriver(driverRequest);
        return new ResponseEntity<>(driverResponse, HttpStatus.CREATED);
    }

    @GetMapping("/get-driver/{id}")
    public ResponseEntity<DriverResponse> getDriverByID(@PathVariable("id") int driverId) {
        DriverResponse driverResponse = driverService.getDriverByID(driverId);
        return new ResponseEntity<>(driverResponse, HttpStatus.OK);
    }

    @GetMapping("/get-all-driver")
    public ResponseEntity<List<DriverResponse>> getAllDriver() {
        List<DriverResponse> driverResponses =  driverService.getAllDriver();
        return new ResponseEntity<>(driverResponses, HttpStatus.OK);
    }
}
