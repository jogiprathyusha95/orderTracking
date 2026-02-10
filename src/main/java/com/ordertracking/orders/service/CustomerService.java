package com.ordertracking.orders.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ordertracking.orders.Entity.Customer;
import com.ordertracking.orders.dto.CustomerDTO;
import com.ordertracking.orders.repository.CustomerRepository;


@Service
public class CustomerService {

    @Autowired
    private CustomerRepository cusrepository;
       
      //1)List of Customers

    public List<CustomerDTO> getAllCustomers() {

        List<Customer> customers= cusrepository.findAll();

        return customers.stream().map(c->{
            CustomerDTO dto=new CustomerDTO();
            dto.setId(c.getId());
            dto.setName(c.getName());
            dto.setEmail(c.getEmail());
            dto.setMobile(c.getMobile());
            return dto;
        }).collect(Collectors.toList());
    }

    
    
}
