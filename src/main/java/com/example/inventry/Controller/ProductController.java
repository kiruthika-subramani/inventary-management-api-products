package com.example.inventry.Controller;

import com.example.inventry.Repository.ProductRepository;
import com.example.inventry.Service.ProductService;
import com.example.inventry.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/products")

public class ProductController {
    private final ProductService service;
    private final ProductRepository productRepository;

    public ProductController(ProductService service, ProductRepository productRepository) {
        this.service = service;
        this.productRepository = productRepository;
    }
    @GetMapping
    public List<Product> getAllProducts()
    {
        return service.getAllProducts();
    }
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id)
    {
        return service.getProductById(id);
    }
    @PostMapping
    public Product createProduct(@RequestBody Product product)
    {
        return service.saveProduct(product);
    }
    @PutMapping("/{id}")
    public Product updateproduct(@PathVariable Long id,@RequestBody Product product)
    {
        return service.updateProduct(id, product);
    }
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
    }
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

}
