package com.ordertracking.orders.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ordertracking.orders.Entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long>{

    public List<Order> findByCustomer_Id(Long cusId);

    public List<Order> findByOrdDateAfter(LocalDate date);
    
    public List<Order> findByStatus(char status);

    


    
    
}
