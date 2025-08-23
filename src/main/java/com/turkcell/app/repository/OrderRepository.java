package com.turkcell.app.repository;

import com.turkcell.app.entity.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository implements  Irepository<Order>
{
    List<Order> orders = new ArrayList<>();

    @Override
    public List<Order> findAll() {
        return orders;
    }
    @Override
    public Order findById(int id) {
        return orders.stream()
                .filter(order -> order.getId() == id)
                .findFirst()
                .orElse(null);
    }
    @Override
    public void save(Order order) {
        orders.add(order);
        System.out.println("Order saved");
    }
    @Override
    public void delete(Order order) {

    }
}