package com.ecom.productcatalog.controller;


import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins="http://localhost:5173/")
public class ProductController {
    public ProductController(ProductService service) {
        this.service = service;
    }

    private final ProductService service;


    @GetMapping
    public List<Product> getProducts(){
        return  service.getAllProducts();
    }

    @GetMapping("/{categoryId}")
    public  List<Product> getProductByCategory(@PathVariable Long id){
        return service.getProductsByCategoryId(id);
    }
}
