package com.example.ecommerce.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.repository.OrderRepository;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository repo;

    public OrderController(OrderRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        return repo.save(order);
    }

    @GetMapping
    public List<Order> getOrders() {
        return repo.findAll();
    }
}
