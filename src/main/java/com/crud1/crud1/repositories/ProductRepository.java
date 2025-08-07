//database and automatically curd operation
package com.crud1.crud1.repositories;

import com.crud1.crud1.entities.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    @Transactional
    Integer deleteProductById(Long id);
}
