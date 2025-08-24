package com.epam.IMSWebApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.epam.IMSWebApp.model.Product;
import com.epam.IMSWebApp.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repository;

    public Product addProduct(Product product) {
        return repository.save(product);  // save() persists the product into DB
    }

    @Override
    public List<Product> getAll() {
        return repository.findAll();  // fetches all products from DB
    }

    @Override
    public Product getProduct(int id) {
        return repository.findById(id).orElse(null);  // returns product or null
    }

    @Override
    public void update(Product product) {
        repository.save(product);  // save() also updates if ID exists
    }

    @Override
    public void delete(int id) {
        repository.deleteById(id);  // deletes by ID
    }
}
