package com.turkcell.app.repository;

import com.turkcell.app.entity.Customer;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepository implements  Irepository<Customer>
{
    List<Customer> customers = new ArrayList<>();

    @Override
    public List<Customer> findAll() {
        return customers;
    }
    @Override
    public Customer findById(int id) {
        return customers.stream()
                .filter(customer -> customer.getId() == id)
                .findFirst()
                .orElse(null);
    }
    @Override
    public void save(Customer customer) {
        customers.add(customer);
        System.out.println("Customer saved");
    }
    @Override
    public void delete(Customer customer) {

    }
}
