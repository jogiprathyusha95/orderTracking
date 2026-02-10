package com.ordertracking.orders.dto;
import jakarta.validation.constraints.*;

public class ProductDTO {
    private Long id;

    @NotBlank(message = "Product name cannot be empty")
    private String name;

    @NotBlank(message = "Category is required")
    private String category;

    @Positive(message = "Price must be greater than zero")
    private double price;

    // Default constructor
    public ProductDTO() {}

    // All-args constructor
    public ProductDTO(Long id, String name, String category, double price) {
        this.id = id;
        
        this.name = name;
        
        this.category = category;

        this.price = price;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
