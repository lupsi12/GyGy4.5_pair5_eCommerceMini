package com.turkcell.app;

import com.turkcell.app.entity.Customer;
import com.turkcell.app.entity.Order;
import com.turkcell.app.entity.OrderItem;
import com.turkcell.app.entity.Product;
import com.turkcell.app.repository.CustomerRepository;
import com.turkcell.app.repository.OrderRepository;
import com.turkcell.app.repository.ProductRepository;
import com.turkcell.app.service.CustomerService;
import com.turkcell.app.service.OrderService;
import com.turkcell.app.service.ProductService;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

    CustomerService customerService = new CustomerService(new CustomerRepository());
    ProductService productService = new ProductService(new ProductRepository());
    OrderService orderService = new OrderService(new OrderRepository(), productService);

    Customer customer = new Customer(1,"Turkcell","turkcell@gmail.com","05553451234");

    customerService.save(customer);

    Customer customer2 = customerService.getById(1);
    System.out.println("Eklenen müşteri maili: "+customer2.getEmail());

    Product product = new Product(2,"Phone",1000,5);

    productService.save(product);

    boolean isStock = productService.stockControl(2,5);
    boolean isStock2 = productService.stockControl(2,10);

    System.out.println(isStock +" "+isStock2);

    List<OrderItem> items = new ArrayList<>();

    items.add(new OrderItem(1, 101, 2, 10));
    items.add(new OrderItem(2, 102, 1, 20));
    items.add(new OrderItem(3, 103, 3, 50));

    Order order = new Order(3,1,items);

    orderService.save(order);

    System.out.println("Sepet Toplam Tutarı: "+orderService.totalPrice(3));

    orderService.stockDecrease(2,1);
    System.out.println("Ürün son adeti: "+ product.getStock());





}
}
