package com.prince.bulk_order_app.repository;

import com.prince.bulk_order_app.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}