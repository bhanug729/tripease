package com.example.tripease.controller;

import com.example.tripease.Enum.Gender;
import com.example.tripease.dto.request.CustomerRequest;
import com.example.tripease.dto.response.CustomerResponse;
import com.example.tripease.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @PostMapping("/add")
    public ResponseEntity<CustomerResponse> addCustomer(@RequestBody CustomerRequest customerRequest) {
        CustomerResponse customerResponse = customerService.addCustomer(customerRequest);
        return new ResponseEntity<>(customerResponse, HttpStatus.CREATED);
    }

    @GetMapping("/get/customer-id/{id}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable("id") int customerId) {
        CustomerResponse customerResponse = customerService.getCustomer(customerId);
        return new ResponseEntity<>(customerResponse, HttpStatus.OK);
    }

    @GetMapping("/get/gender/{gender}")
    public ResponseEntity<List<CustomerResponse>> getAllByGender(@PathVariable("gender") Gender gender) {
        List<CustomerResponse> customerResponses = customerService.getAllByGender(gender);
        return new ResponseEntity<>(customerResponses, HttpStatus.OK);
    }

    @GetMapping("/get")
    public ResponseEntity<List<CustomerResponse>> getAllByGenderAndAge(@RequestParam("gender") Gender gender,
                                                       @RequestParam("age") int age) {
        List<CustomerResponse> customerResponses = customerService.getAllByGenderAndAge(gender, age);
        return new ResponseEntity<>(customerResponses, HttpStatus.OK);
    }

    @GetMapping("/get-by-age-greater-than")
    public ResponseEntity<List<CustomerResponse>> getAllByGenderAndAgeGreaterThan(@RequestParam("gender") Gender gender,
                                                       @RequestParam("age") int age) {
        List<CustomerResponse> customerResponses = customerService.getAllByGenderAndAgeGreaterThan(gender, age);
        return new ResponseEntity<>(customerResponses, HttpStatus.OK);
    }

    @GetMapping("/get-by-age-lower-than")
    public ResponseEntity<List<CustomerResponse>> getAllByGenderAndAgeLowerThan(@RequestParam("gender") String gender,
                                                                  @RequestParam("age") int age) {
        List<CustomerResponse> customerResponses = customerService.getAllByGenderAndAgeLowerThan(gender, age);
        return new ResponseEntity<>(customerResponses, HttpStatus.OK);
    }

}
