package com.prince.bulk_order_app.repository;

import com.prince.bulk_order_app.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository
        extends JpaRepository<Order, Long> {
}