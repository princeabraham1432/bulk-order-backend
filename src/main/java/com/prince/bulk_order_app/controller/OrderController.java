package com.prince.bulk_order_app.controller;

import com.prince.bulk_order_app.model.Order;
import com.prince.bulk_order_app.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired
    private OrderService service;

    @GetMapping
    public List<Order> getOrders() {

        return service.getOrders();
    }

    @PostMapping
    public Order addOrder(
            @RequestBody Order order) {

        return service.addOrder(order);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(
            @PathVariable Long id) {

        service.deleteOrder(id);

        return "Order Deleted";
    }
}