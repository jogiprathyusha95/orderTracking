package com.ordertracking.orders.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ordertracking.orders.Entity.OrderItems;
import com.ordertracking.orders.dto.OrderItemDTO;
import com.ordertracking.orders.dto.OrderItemsProductDTO;
import com.ordertracking.orders.exceptions.ResourceNotFoundException;
import com.ordertracking.orders.repository.OrderItemsRepository;

@Service
public class OrderItemsService {

    @Autowired
    private OrderItemsRepository orderItemsRepository;

    public List<OrderItemDTO> getOrderItemsByOrderId(Long ordId){
        List<OrderItems> items = orderItemsRepository.findByOrder_OrdId(ordId);
           if (items.isEmpty()) {
              throw new ResourceNotFoundException("No items found for order id " + ordId);
           }

        return items.stream().map(o->{
            OrderItemDTO dto=new OrderItemDTO();
            dto.setProductName(o.getProduct().getName());
            dto.setQuantity(o.getQty());
            dto.setPrice(o.getPrice());
            return dto;
        }).collect(Collectors.toList());

    }
     public List<OrderItemsProductDTO> getOrderItemsByProductName(String productName) {

        List<OrderItems> items = orderItemsRepository.findByProduct_Name(productName);

           if (items.isEmpty()) {
              throw new ResourceNotFoundException("No items found for product " + productName);
           }

        return items.stream().map(item -> {
            OrderItemsProductDTO dto = new OrderItemsProductDTO();
            dto.setProductName(item.getProduct().getName());
            dto.setCustomerName(item.getOrder().getCustomer().getName());
            dto.setQuantity(item.getQty());
            dto.setPrice(item.getPrice());
            dto.setOrderDate(item.getOrder().getOrdDate());
            return dto;
        }).collect(Collectors.toList());
    }
    
}
