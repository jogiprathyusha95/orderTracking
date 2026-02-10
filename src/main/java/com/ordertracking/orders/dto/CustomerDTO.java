package com.ordertracking.orders.dto;

import jakarta.validation.constraints.*;

public class CustomerDTO {
    private Long id;

    @NotBlank(message="Customer name cannot be empty")
    private String name;
    @Email(message = "Email cannot be empty")
    private String email;
    @NotNull(message = "Mobile number is required")
    @Digits(integer = 10,fraction = 0,message = "Mobile number must be 10 digits")
    private Long mobile;

    // Default constructor
    public CustomerDTO() {}

    // All-args constructor
    public CustomerDTO(Long id, String name, String email, Long mobile) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getMobile() { return mobile; }
    public void setMobile(Long mobile) { this.mobile = mobile; }
}
