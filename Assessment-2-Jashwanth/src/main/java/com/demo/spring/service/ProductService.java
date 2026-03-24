package com.demo.spring.service;

import com.demo.spring.entity.Product;
import com.demo.spring.repository.ProductRepository;
import com.demo.spring.exceptions.ProductExistsException;
import com.demo.spring.exceptions.ProductNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        Optional<Product> productOp = productRepository.findById(id);
        if (productOp.isPresent()) {
            return productOp.get();
        } else {
            throw new ProductNotFoundException("Product with Id " + id + " Not found");
        }
    }

    public Product addProduct(Product product) {
        if (product.getId() != null && productRepository.existsById(product.getId())) {
            throw new ProductExistsException("Product exists in database");
        }
        product.setId(null);
        return productRepository.save(product);
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> getProductsByPriceLessThan(Double price) {
        return productRepository.findByPriceLessThan(price);
    }
}