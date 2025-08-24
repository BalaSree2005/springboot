package com.example.dao;

import com.example.model.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository
@Transactional
public class ProductDaoImpl implements ProductDao {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Product product) {
        entityManager.persist(product);
    }

    public void update(Product product) {
        entityManager.merge(product);
    }

    public void delete(int id) {
        Product p = entityManager.find(Product.class, id);
        if (p != null) entityManager.remove(p);
    }

    public Product getById(int id) {
        return entityManager.find(Product.class, id);
    }

    public List<Product> getAll() {
        return entityManager.createQuery("FROM Product", Product.class).getResultList();
    }
}
