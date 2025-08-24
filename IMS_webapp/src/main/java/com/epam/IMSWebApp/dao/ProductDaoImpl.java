package com.epam.IMSWebApp.dao;

import com.epam.IMSWebApp.model.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class ProductDaoImpl implements ProductDao {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Product addProduct(Product p) {
        em.persist(p);
        return p;
    }

    @Override
    public Product getProductById(int id) {
        return em.find(Product.class, id);
    }

    @Override
    public List<Product> getAllProducts() {
        return em.createQuery("from Product", Product.class).getResultList();
    }

    @Override
    public void updateProduct(Product p) {
        em.merge(p);
    }

    @Override
    public void deleteProduct(int id) {
        Product p = getProductById(id);
        if (p != null) {
            em.remove(p);
        }
    }
}
