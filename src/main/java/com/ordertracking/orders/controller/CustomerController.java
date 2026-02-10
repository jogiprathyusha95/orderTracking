package com.ordertracking.orders.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.ordertracking.orders.dto.CustomerDTO;
import com.ordertracking.orders.service.CustomerService;


@RestController
@RequestMapping("/api/customers")


public class CustomerController {

    @Autowired
    private CustomerService cusService;

    @GetMapping
    public List<CustomerDTO> getCustomers() {
        return cusService.getAllCustomers();
    }
}
