package com.example.CafeSystem.Service;

import com.example.CafeSystem.Entities.Order;
import com.example.CafeSystem.Entities.OrderItem;
import com.example.CafeSystem.Entities.Product;
import com.example.CafeSystem.Repository.OrderItemRepository;
import com.example.CafeSystem.Repository.OrderRepository;
import com.example.CafeSystem.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderItemService {
    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;


    public List<OrderItem> getOrderItems() {
        return orderItemRepository.findAll();
    }

    public OrderItem getOrderItem(Long id) {
        return orderItemRepository.findById(id).orElseThrow(() -> new RuntimeException("OrderItem not found"));
    }

    public OrderItem addOrderItem(OrderItem orderItem) {
        Long orderId = orderItem.getOrder().getId();
        System.out.println(orderId);
        Long ProductId = orderItem.getProduct().getId();
        System.out.println(ProductId);
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        Product product = productRepository.findById(ProductId).orElseThrow(() -> new RuntimeException("Product not found"));
        orderItem.setProduct(product);
        orderItem.setOrder(order);
        orderItem.setPrice((product.getPrice()) * (orderItem.getQuantity()));
        return orderItemRepository.save(orderItem);

    }

    public String deleteOrderItem(Long id) {
        if (!orderItemRepository.existsById(id)) {
            throw new RuntimeException("OrderItem not found");
        }
        orderItemRepository.deleteById(id);
        return "OrderItem deleted successfully";

    }

    public OrderItem updateOrderItem(Long id, OrderItem newOrderItem) {
        OrderItem orderItem = getOrderItem(id);
        if (newOrderItem.getProduct() == null || newOrderItem.getOrder() == null) {
            throw new RuntimeException("Product or Order is missing");
        }
        if (orderItem != null) {
            Long productId = newOrderItem.getProduct().getId();
            Long orderId = newOrderItem.getOrder().getId();


            Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
            Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));

            orderItem.setQuantity(newOrderItem.getQuantity());
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setPrice(product.getPrice() * newOrderItem.getQuantity());

            return orderItemRepository.save(orderItem);
        } else throw new RuntimeException("OrderItem not found");


    }
}
