package com.demo.spring.Services;

import com.demo.spring.Entities.Product;
import com.demo.spring.Repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public Product save(Product p) {
        return productRepository.save(p);
    }

   public List<Product> findByCategory(String category){
        return productRepository.findByCategory(category);
   }

    public List<Product> findByPriceLessThan(Double price){
        return productRepository.findByPriceLessThan(price);
    }

}
