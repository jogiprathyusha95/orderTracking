package com.ordertracking.orders.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.ordertracking.orders.Entity.Customer;
import com.ordertracking.orders.Entity.Order;
import com.ordertracking.orders.Entity.OrderItems;
import com.ordertracking.orders.Entity.Product;
import com.ordertracking.orders.dto.CreateOrderRequestDTO;
import com.ordertracking.orders.dto.OrderDTO;
import com.ordertracking.orders.dto.OrderDetailDTO;
import com.ordertracking.orders.dto.OrderItemDTO;
import com.ordertracking.orders.dto.OrderItemRequestDTO;
import com.ordertracking.orders.exceptions.BadRequestException;
import com.ordertracking.orders.exceptions.ResourceNotFoundException;
import com.ordertracking.orders.repository.CustomerRepository;
import com.ordertracking.orders.repository.OrderRepository;
import com.ordertracking.orders.repository.ProductRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CustomerRepository customerRepository;

    //List of Orders by customer id
    public List<OrderDTO> getOrdersByCustomer(Long customerId) {

    List<Order> orders = orderRepository.findByCustomer_Id(customerId);
    if (orders.isEmpty()) {
        throw new ResourceNotFoundException("No orders found for customer id " + customerId);
    }


    return orders.stream().map(o -> {
        OrderDTO dto = new OrderDTO();
        dto.setOrderId(o.getOrdId());
        dto.setOrderDate(o.getOrdDate());
        dto.setStatus(o.getStatus());
        return dto;
    }).toList();
    }


    public List<OrderDTO> getOrdersAfterDate(LocalDate date) {

    
    return orderRepository.findByOrdDateAfter(date).stream().map(o -> {
        OrderDTO dto = new OrderDTO();
        dto.setOrderId(o.getOrdId());
        dto.setOrderDate(o.getOrdDate());
        dto.setStatus(o.getStatus());
        return dto;
    }).toList();
    }

    public List<OrderDTO> getOrdersByStatus(String status){
        if (status == null || status.length() != 1) {
        throw new BadRequestException("Status must be a single character");
     }

        char statusChar = status.charAt(0);
        List<Order>orders= orderRepository.findByStatus(statusChar);
        if (orders.isEmpty()) {
            throw new ResourceNotFoundException("No orders found with status " + status);
        }

        
        return orders.stream().map(o -> {
        OrderDTO dto = new OrderDTO();
        dto.setOrderId(o.getOrdId());
        dto.setOrderDate(o.getOrdDate());
        dto.setStatus(o.getStatus());
        return dto;
    }).toList();
    }
    


    public Order creatOrder(CreateOrderRequestDTO request){ 
        Customer customer=customerRepository.findById(request.getCustomerId()).orElseThrow(()->new ResourceNotFoundException("Customer not found with id"+request.getCustomerId()));

        Order order=new Order();
        order.setCustomer(customer);
        order.setOrdDate(LocalDate.now());
        order.setDeliveryDate(LocalDate.now().plusDays(2));
        order.setStatus('n');

        List<OrderItems> orderItemsList = new ArrayList<>();

        for(OrderItemRequestDTO itemReq:request.getItems()){

            Product product = productRepository.findById(itemReq.getProductId()).orElseThrow(() -> new RuntimeException("Product Not Found"));
            OrderItems item = new OrderItems();
            item.setOrder(order);
            item.setProduct(product);
            item.setQty(itemReq.getQuantity());
            item.setPrice(product.getPrice());

            orderItemsList.add(item);
        }

        order.setOrderItems((orderItemsList));
        return orderRepository.save(order);

    }


    public OrderDetailDTO getOrderDetails(Long ordId){
        Order order=orderRepository.findById(ordId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        OrderDetailDTO dto = new OrderDetailDTO();

        dto.setOrderId(order.getOrdId());
        dto.setOrderDate(order.getOrdDate());
        dto.setDeliveryDate(order.getDeliveryDate());
        dto.setStatus(order.getStatus());
        dto.setCustomerName(order.getCustomer().getName());

        
        List<OrderItemDTO> items = order.getOrderItems()
            .stream()
            .map(oi -> {
                OrderItemDTO itemDTO = new OrderItemDTO();
                itemDTO.setProductName(oi.getProduct().getName());
                itemDTO.setQuantity(oi.getQty());
                itemDTO.setPrice(oi.getPrice());
                return itemDTO;
            })
            .toList();

        dto.setItems(items);
        return dto;

    }
   
}
