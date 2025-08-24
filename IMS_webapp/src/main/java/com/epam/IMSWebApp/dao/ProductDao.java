// ProductDao.java
package com.epam.IMSWebApp.dao;

import java.util.List;
import com.epam.IMSWebApp.model.Product;

public interface ProductDao {
    Product addProduct(Product p);
    Product getProductById(int id);
    List<Product> getAllProducts();
    void updateProduct(Product p);
    void deleteProduct(int id);
}
