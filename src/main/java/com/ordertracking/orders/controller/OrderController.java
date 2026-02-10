package com.ordertracking.orders.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ordertracking.orders.Entity.Order;
import com.ordertracking.orders.dto.CreateOrderRequestDTO;
import com.ordertracking.orders.dto.OrderDTO;
import com.ordertracking.orders.dto.OrderDetailDTO;
import com.ordertracking.orders.service.OrderService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    //List of Orders by customer id
    @GetMapping("/customer/{customerId}")
    public List<OrderDTO> getOrdersByCustomerId(@PathVariable Long customerId) {
        return orderService.getOrdersByCustomer(customerId);
    }
    

    //4.List of Orders after a given date
    @GetMapping("/afterGivenDate")
    public List<OrderDTO> getOrdersAfterDate(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return orderService.getOrdersAfterDate(date);
    }

    @GetMapping("/status/{status}")
    public List<OrderDTO> getOrderByStatus(@PathVariable String status) {

      
        return orderService.getOrdersByStatus(status);
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createOrder(@Valid @RequestBody CreateOrderRequestDTO request) {
         Order order=orderService.creatOrder(request);
         Map<String, Object> response = new HashMap<>();
         response.put("message", "Order created successfully");
         response.put("orderId", order.getOrdId());

    return new ResponseEntity<>(response, HttpStatus.CREATED);
    
    }
   
    @GetMapping("/{ordId}")
    public OrderDetailDTO getOrderDetails(@PathVariable Long ordId) {
        return orderService.getOrderDetails(ordId);
    }
    
   
}
