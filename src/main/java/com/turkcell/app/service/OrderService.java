package com.turkcell.app.service;

import com.turkcell.app.entity.Order;
import com.turkcell.app.entity.OrderItem;
import com.turkcell.app.entity.Product;
import com.turkcell.app.repository.Irepository;

import java.util.List;

public class OrderService {
    Irepository<Order> orderRepository;
    Irepository<Product> productRepository;
    public OrderService(Irepository<Order> orderRepository, Irepository<Product> productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public void save(int id,int customerId, List<OrderItem> orderItems)
    {
        Order order = new Order(id,customerId,orderItems);
        System.out.println(order.getId());
        orderRepository.save(order);
    }

    public void orderCreate(int orderId){
        Order order = orderRepository.findById(orderId);
        for (OrderItem orderItem : order.getOrderItems()) {
            stockDecrease(orderItem.getProductId(),orderItem.getQuantity());
        }
        System.out.println("Toplam Tutar "+order.getTotalPrice());
    }
    public void stockDecrease(int id, int count)
    {
        Product product = productRepository.findById(id);
        product.setStock(product.getStock()-count);

        System.out.println(product.getStock()+" adet kaldı "+product.getName());
    }
}