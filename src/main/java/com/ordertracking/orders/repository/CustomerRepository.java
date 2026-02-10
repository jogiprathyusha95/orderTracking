package com.ordertracking.orders.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ordertracking.orders.Entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long>{

    
} 