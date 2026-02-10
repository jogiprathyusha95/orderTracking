package com.ordertracking.orders.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public class CreateOrderRequestDTO {

    @NotNull(message = "Customer id is required")
    private Long customerId;

    @NotEmpty(message = "Order must contain at least one item")
    @Valid
    private List<OrderItemRequestDTO> items;
    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
    public List<OrderItemRequestDTO> getItems() {
        return items;
    }
    public void setItems(List<OrderItemRequestDTO> items) {
        this.items = items;
    }
    
}
