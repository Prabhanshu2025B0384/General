package com.ecom.productcatalog.service;


import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service

public class ProductService {
    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    private final ProductRepository repo;


    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public List<Product> getProductsByCategoryId(Long id ){
        return repo.findByCategoryId(id);
    }
}
