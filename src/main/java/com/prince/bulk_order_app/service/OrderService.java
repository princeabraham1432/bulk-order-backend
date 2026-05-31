package com.prince.bulk_order_app.service;

import com.prince.bulk_order_app.model.Order;
import com.prince.bulk_order_app.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    public List<Order> getOrders() {

        return repository.findAll();
    }

    public Order addOrder(
            Order order) {

        return repository.save(order);
    }

    public void deleteOrder(Long id) {

        repository.deleteById(id);
    }
}