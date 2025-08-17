package com.turkcell.app.service;

import com.turkcell.app.entity.Customer;
import com.turkcell.app.repository.Irepository;

public class CustomerService
{
    Irepository<Customer> customerRepository;
    public CustomerService(Irepository<Customer> customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void save(Customer customer)
    {
        if (customer.getEmail().length() < 4)
            return;
        if (!customer.getEmail().contains("@"))
            return;
        if (customer.getPhone().length() < 4)
            return;

        customerRepository.save(customer);
    }

    public Customer getById(int id) {
        return customerRepository.findById(id);
    }
}
