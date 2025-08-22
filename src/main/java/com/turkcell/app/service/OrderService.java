package com.turkcell.app.service;

import com.turkcell.app.entity.Order;
import com.turkcell.app.entity.Product;
import com.turkcell.app.repository.Irepository;
import com.turkcell.app.repository.OrderRepository;

public class OrderService {
    Irepository<Order> orderRepository;
    ProductService productService;
    public OrderService(Irepository<Order> orderRepository, ProductService productService) {
        this.orderRepository = orderRepository;
        this.productService = productService;
    }

    public void save(Order order)
    {
        orderRepository.save(order);
    }

    public void stockDecrease(int id, int count)
    {
        Product product = productService.getById(id);
        product.setStock(product.getStock()-count);
    }
    public double totalPrice(int id)
    {
        return ((OrderRepository)orderRepository).totalPrice(id);
    }


}