package com.turkcell.app.service;

import com.turkcell.app.entity.Product;
import com.turkcell.app.repository.Irepository;
import com.turkcell.app.repository.ProductRepository;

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
        return ((ProductRepository)productRepository).stockControl(id,count);
    }

    public Product getById(int id) {
        return productRepository.findById(id);
    }


}
