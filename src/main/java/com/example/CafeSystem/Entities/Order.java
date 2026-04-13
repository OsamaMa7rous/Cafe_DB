package com.example.CafeSystem.Entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private LocalDateTime time;
    private double totalPrice;

    public Order() {
    }

    public Order(Long id, LocalDateTime time, double totalPrice) {
        this.id = id;
        this.time = time;
        this.totalPrice = totalPrice;
    }

    public Order(Long id, double totalPrice) {
        this.id = id;
        this.totalPrice = totalPrice;
    }

    public Order(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
