    package com.turkcell.app.repository;

    import com.turkcell.app.entity.Product;
    import java.util.ArrayList;
    import java.util.List;

    public class ProductRepository implements  Irepository<Product>
    {
        List<Product> products = new ArrayList<>();

        @Override
        public List<Product> findAll() {
            return products;
        }
        @Override
        public Product findById(int id) {
            return products.stream()
                    .filter(product -> product.getId() == id)
                    .findFirst()
                    .orElse(null);
        }
        @Override
        public void save(Product product) {
            products.add(product);
            System.out.println("Product saved");
        }
        @Override
        public void delete(Product product) {

        }
        public boolean stockControl(int id, int count)
        {
            Product product = products.stream()
                    .filter(t -> t.getId() == id)
                    .findFirst()
                    .orElse(null);

            if (product.getStock() < count)
                return false;

            return true;
        }
    }