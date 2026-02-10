package com.ordertracking.orders.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ordertracking.orders.Entity.OrderItemId;
import com.ordertracking.orders.Entity.OrderItems;

@Repository
public interface OrderItemsRepository extends JpaRepository<OrderItems,OrderItemId>{

    List<OrderItems> findByOrder_OrdId(Long ordId);

    List<OrderItems> findByProduct_Name(String name);
    
}
