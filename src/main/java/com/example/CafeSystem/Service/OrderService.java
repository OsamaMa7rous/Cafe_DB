package com.example.CafeSystem.Service;

import com.example.CafeSystem.Entities.Order;
import com.example.CafeSystem.Repository.OrderRepository;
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

    public Order getOrder(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found in order service"));
    }

    public Order createOrder(Order order) {
        return repository.save(order);

    }

    public String deleteOrder(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Order not found in order service");
        }
        repository.deleteById(id);
        return "Order deleted successfully";

    }

    public Order updateOrder(Long id, Order newOrder) {
        Order order = getOrder(id);
        if (order != null) {
            order.setTime(newOrder.getTime());
            order.setTotalPrice(newOrder.getTotalPrice());
            return repository.save(order);

        } else throw new RuntimeException("Order not found in order service");

    }

}
