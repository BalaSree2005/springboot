package com.example.ims.service;

import com.example.ims.dao.ProductDao;
import com.example.ims.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductDao dao;

    public void addProduct(Product p) { dao.add(p); }
    public void updateProduct(Product p) { dao.update(p); }
    public void deleteProduct(int id) { dao.delete(id); }
    public Product getProduct(int id) { return dao.getById(id); }
    public List<Product> getAllProducts() { return dao.getAll(); }
}
