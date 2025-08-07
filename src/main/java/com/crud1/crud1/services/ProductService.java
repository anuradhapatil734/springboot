//main logic
package com.crud1.crud1.services;

import com.crud1.crud1.entities.Product;

import java.util.List;

public interface ProductService {
    Product createProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(long id);

    Product updateProduct(Product product);

    boolean deleteProduct(long id);


}
