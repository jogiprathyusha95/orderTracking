package com.ordertracking.orders.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.ordertracking.orders.Entity.Product;
import com.ordertracking.orders.dto.ProductDTO;
import com.ordertracking.orders.exceptions.BadRequestException;
import com.ordertracking.orders.exceptions.ResourceNotFoundException;
import com.ordertracking.orders.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository prodRepository;
    //List of Products by pagination 
    public Page<ProductDTO> getProducts(int page, int size) {
        if (page < 0 || size <= 0) {
        throw new BadRequestException("Page must be >= 0 and size must be > 0");
        }
        Page<Product> productspage = prodRepository.findAll(PageRequest.of(page, size));
        if (productspage.isEmpty()) {
            throw new ResourceNotFoundException("No products found");
        }
        return productspage.map(p -> {
            ProductDTO dto = new ProductDTO();
            dto.setId(p.getProd_id());
            dto.setName(p.getName());
            dto.setPrice(p.getPrice());
            return dto;
        });
    }

    public List<Product> getProductsMatchByName(String name){
        List<Product> products = prodRepository.findByName(name);
        if (products.isEmpty()) {
            throw new ResourceNotFoundException("No products found with name " + name);
        }

        return prodRepository.findByName(name);
    }
    
}
