package com.epam.IMSWebApp.service;

import java.util.List;
import com.epam.IMSWebApp.model.Product;

public interface ProductService {
    Product addProduct(Product product);
    List<Product> getAll();
    Product getProduct(int id);
    void update(Product product);
    void delete(int id);
}
