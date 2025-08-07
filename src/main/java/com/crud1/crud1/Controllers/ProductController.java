//Handles incoming HTTP requests (from browser, mobile app, etc.).
package com.crud1.crud1.Controllers;

import com.crud1.crud1.entities.Product;
import com.crud1.crud1.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService productService; //calls service layer

    @PostMapping("create-product")
    public Product createProduct(@RequestBody Product product) {
       return productService.createProduct(product) ;

    }
    @GetMapping("/all-product")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    /*public Product getProductById(@PathVariable("id")  Long id){
        return productService.getProductById(id);*/

    @GetMapping("/product-id/{id}")
    public ResponseEntity<?> getProductById(@PathVariable ("id")Long id){
        Product productById = productService.getProductById(id);
        if (productById != null)
        {
        return ResponseEntity.ok().body(productById);
        }
        return ResponseEntity.ok("Product not found");
    }

    @PutMapping("/update-product")
    public Product updateProduct(@RequestBody Product product) {
        return productService.updateProduct(product);
    }

    @DeleteMapping("/delete-product/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable ("id")Long id){
        return ResponseEntity.ok(productService.deleteProduct(id));
    }

}

