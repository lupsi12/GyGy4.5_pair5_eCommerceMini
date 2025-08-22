package com.turkcell.app.repository;

import com.turkcell.app.entity.Order;
import com.turkcell.app.entity.OrderItem;
import com.turkcell.app.entity.Product;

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
        double totalPrice = 0;

        for (OrderItem item : order.getOrderItems()) {
            totalPrice += item.getPrice() * item.getQuantity();
        }

        order.setTotalPrice(totalPrice);
        orders.add(order);
        System.out.println("Order saved");
    }
    @Override
    public void delete(Order order) {

    }
    public double totalPrice(int id)
    {
        Order order = orders.stream()
                .filter(o -> o.getId() == id)
                .findFirst()
                .orElse(null);
        return order.getTotalPrice();
    }
}