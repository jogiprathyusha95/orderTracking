package com.ordertracking.orders.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ordertracking.orders.Entity.Product;
import com.ordertracking.orders.dto.ProductDTO;
import com.ordertracking.orders.service.ProductService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/products")

public class ProductController {
    
    @Autowired
    private ProductService productService;

    @GetMapping
    public Page<ProductDTO> getAllProducts(@RequestParam int page ,@RequestParam int size) {
        return productService.getProducts(page,size);
    }    

    @GetMapping("/by-name")
    public List<Product> getMethodName(@RequestParam String name) {
        return productService.getProductsMatchByName(name);
    }
    
}
