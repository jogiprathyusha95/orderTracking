package com.ordertracking.orders.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cusId;
    private String name;
    private String email;
    private Long mobile;

    @JsonIgnore
    @OneToMany(mappedBy = "customer")
    private List<Order> orders;

    
    public Customer(){
        
    }
    
    public Customer(Long id, String name, String email, Long mobile) {
        this.cusId = id;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
    }
    public Long getId() {
        return cusId;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public Long getMobile() {
        return mobile;
    }
    public void setId(Long id) {
        this.cusId = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setMobile(Long mobile) {
        this.mobile = mobile;
    }
    

}
