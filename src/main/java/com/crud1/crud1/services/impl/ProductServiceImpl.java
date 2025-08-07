//
package com.crud1.crud1.services.impl;
import com.crud1.crud1.entities.Product;
import com.crud1.crud1.repositories.ProductRepository;
import com.crud1.crud1.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;//invoke repository

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);//insert
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();//all-data
    }

    @Override
    public Product getProductById(long id) {
        Optional<Product> product= productRepository.findById(id);
        if (product.isPresent())
        {
            return product.get();
        }
        return null;
    }

    @Override
    public Product updateProduct(Product product) {
        Optional<Product> product1= productRepository.findById(product.getId());
                if(product1.isPresent()){
                    product1.get().setId(product.getId());
                    product1.get().setProductName(product.getProductName());
                    product1.get().setProductPrice(product.getProductPrice());
                    return productRepository.save(product1.get());
                }
             return  null;
    }

    @Override
    public boolean deleteProduct(long id) {
        Integer product = productRepository.deleteProductById(id);
        return product > 0; //return true or false
    }
}
