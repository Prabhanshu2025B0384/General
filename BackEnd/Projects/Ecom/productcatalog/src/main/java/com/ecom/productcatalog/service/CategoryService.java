package com.ecom.productcatalog.service;

import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CategoryService {

    private CategoryRepository repo;
    CategoryService(CategoryRepository repp){
        repo=repp;
    }

    public List<Category> getAllCategories() {
        return repo.findAll();
    }
}
