package com.example.ims.dao;

import com.example.ims.model.Product;
import java.util.List;

public interface ProductDao {
    void add(Product product);
    void update(Product product);
    void delete(int id);
    Product getById(int id);
    List<Product> getAll();
}
