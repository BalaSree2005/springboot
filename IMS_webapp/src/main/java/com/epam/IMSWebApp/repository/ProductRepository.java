package com.epam.IMSWebApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.epam.IMSWebApp.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    // No need to write any method here; JpaRepository provides all CRUD methods
}
