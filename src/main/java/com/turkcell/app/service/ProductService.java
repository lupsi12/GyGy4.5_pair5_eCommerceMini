package com.turkcell.app.service;

import com.turkcell.app.entity.Customer;
import com.turkcell.app.entity.Product;
import com.turkcell.app.repository.Irepository;

public class ProductService {
    Irepository<Product> productRepository;
    public ProductService(Irepository<Product> productRepository) {
        this.productRepository = productRepository;
    }

    public void save(Product product)
    {
        productRepository.save(product);
    }

    public boolean stockControl(int id, int count)
    {
        Product product = productRepository.findById(id);

        if (product.getStock() < count)
            return false;

        return true;
    }

    public Product getById(int id) {
        return productRepository.findById(id);
    }


}
