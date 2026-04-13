package com.example.CafeSystem.Controller;

import com.example.CafeSystem.Entities.Order;
import com.example.CafeSystem.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("/orders")
public class OrderController {
    @Autowired
    private OrderService service;

    @GetMapping("/orders")
    public List<Order> getOrders() {
        return service.getOrders();
    }

    @GetMapping("/orders/{id}")
    public Order getOrder(@PathVariable Long id) {
        return service.getOrder(id);
    }

    @PostMapping("/orders")
    public Order addOrder(@RequestBody Order order) {
        return service.createOrder(order);

    }

    @DeleteMapping("/orders/{id}")
    public String deleteOrder(@PathVariable Long id) {
        return service.deleteOrder(id);
    }

    @PutMapping("/orders/{id}")
    public Order updateOrder(@PathVariable Long id, @RequestBody Order order) {
        return service.updateOrder(id, order);
    }

}
