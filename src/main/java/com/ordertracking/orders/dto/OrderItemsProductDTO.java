package com.ordertracking.orders.dto;


import java.time.LocalDate;

public class OrderItemsProductDTO {

    private String productName;
    private String customerName;
    private int quantity;
    private double price;
    private LocalDate orderDate;

    public OrderItemsProductDTO() {}

    public OrderItemsProductDTO(String productName, String customerName,
                               int quantity, double price, LocalDate orderDate) {
        this.productName = productName;
        this.customerName = customerName;
        this.quantity = quantity;
        this.price = price;
        this.orderDate = orderDate;
    }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }
}
