package com.example.CafeSystem.Controller;


import com.example.CafeSystem.Entities.OrderItem;
import com.example.CafeSystem.Service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class OrderItemController {
    @Autowired
    private OrderItemService service;

    @GetMapping("/orderItem")
    public List<OrderItem> getOrderItems() {
        return service.getOrderItems();
    }

    @GetMapping("/orderItem/{id}")
    public OrderItem getOrderItem(@PathVariable Long id) {
        return service.getOrderItem(id);
    }

    @PostMapping("/orderItem")
    public OrderItem addOrderItem(@RequestBody OrderItemDTO orderItem) {
        return service.addOrderItem(orderItem);

    }

    @DeleteMapping("/orderItem/{id}")
    public String deleteOrderItem(@PathVariable Long id) {
        return service.deleteOrderItem(id);
    }

    @PutMapping("/orderItem/{id}")
    public OrderItem updateOrderItem(@PathVariable Long id, @RequestBody OrderItem orderItem) {
        return service.updateOrderItem(id, orderItem);
    }
}
