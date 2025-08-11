package com.example.inventry.Service;

import com.example.inventry.Repository.ProductRepository;
import com.example.inventry.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public List<Product> getAllProducts()
    {
        return productRepository.findAll();
    }
    public Product getProductById(Long id){
        return productRepository.findById(id).orElse(null);
    }
    public Product saveProduct(Product product){
        return productRepository.save(product);
    }
    public Product updateProduct(Long id, Product updateProduct)
    {
        return productRepository.findById(id).map(product -> {product.setName(updateProduct.getName());
        product.setQuantity(updateProduct.getQuantity());
        product.setPrice(updateProduct.getPrice());
        return productRepository.save(product);
        }).orElse(null);
    }
 public void deleteProduct(Long id)
 {
     productRepository.deleteById(id);
 }
}
