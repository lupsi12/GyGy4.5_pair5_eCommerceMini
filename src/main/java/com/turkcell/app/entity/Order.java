package com.turkcell.app.entity;

import java.util.List;

public class Order {
    private int id;
    private int customerId;
    private List<OrderItem> orderItems;
    private double totalPrice;

    public Order(int id, int customerId, List<OrderItem> orderItems) {
        ///this.id = UUID.randomUUID().toString().hashCode();
        this.id = id;
        this.customerId = customerId;
        this.orderItems = orderItems;

        double totalPrice = 0;
        for (OrderItem item : orderItems) {
            totalPrice += item.getPrice() * item.getQuantity();
        }

        this.totalPrice = totalPrice;
    }
    public Order() {
        //this.id = UUID.randomUUID().toString().hashCode();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
