package com.example.customer.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @GetMapping
    public String getCustomers() {

        return "Customer Service is running successfully!";

    }

    @GetMapping("/{id}")
    public String getCustomerById(
            @PathVariable int id) {

        return "Customer ID: " + id;

    }
}
