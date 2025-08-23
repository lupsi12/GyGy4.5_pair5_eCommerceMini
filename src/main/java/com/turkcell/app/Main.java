package com.turkcell.app;

import com.turkcell.app.entity.Customer;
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
    ProductRepository productRepository = new ProductRepository();
    ProductService productService = new ProductService(productRepository);
    OrderService orderService = new OrderService(new OrderRepository(),productRepository );

    Customer customer = new Customer(1,"Turkcell","turkcell@gmail.com","05553451234");

    customerService.save(customer);

    Customer customer2 = customerService.getById(1);
    System.out.println("Eklenen müşteri maili: "+customer2.getEmail());

    Product product = new Product(1,"Phone",100,5);
    Product product1 = new Product(2,"PC",10,54);
    Product product2 = new Product(3,"TV",1,70);
    Product product3 = new Product(4,"airpods",20,5);
    Product product4 = new Product(5,"mouse",50,24);

    productService.save(product);
    productService.save(product1);
    productService.save(product2);
    productService.save(product3);
    productService.save(product4);

//    boolean isStock = productService.stockControl(2,5);
//    boolean isStock2 = productService.stockControl(2,10);
//
//    System.out.println(isStock +" "+isStock2);

    List<OrderItem> items = new ArrayList<>();

    items.add(new OrderItem(1, 1, 2, 10));
    items.add(new OrderItem(2, 2, 1, 20));
    items.add(new OrderItem(3, 3, 3, 50));
    items.add(new OrderItem(4, 4, 1, 20));
    items.add(new OrderItem(5, 5, 3, 50));

    orderService.save(3,1,items);

    //orderService.stockDecrease(2,1);
    //System.out.println("Ürün son adeti: "+ product.getStock());
    orderService.orderCreate(3);





}
}
