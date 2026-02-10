package com.ordertracking.orders.Entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Product{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long prod_id;
    private String name;
    private String description;
    private double price;
    @OneToMany(mappedBy = "product")
    private List<OrderItems> orderItems;

    public Product(){}
    public Product(Long prod_id, String name, String description, double price) {
        this.prod_id = prod_id;
        this.name = name;
        this.description = description;
        this.price = price;
    }
    public Long getProd_id() {
        return prod_id;
    }
    public void setProd_id(Long prod_id) {
        this.prod_id = prod_id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    

}