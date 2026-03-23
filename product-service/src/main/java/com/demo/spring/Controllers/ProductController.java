package com.demo.spring.Controllers;

import com.demo.spring.Entities.Product;
import com.demo.spring.Repositories.ProductRepository;
import com.demo.spring.Services.ProductService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Product>> findAllProducts(){
        return ResponseEntity.ok(productService.findAll());
    }



    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.findById(id).orElse(null);
        return ResponseEntity.ok(product);
    }



    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE,consumes =MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Product> storeProduct(@RequestBody Product p){
        return ResponseEntity.ok(productService.save(p));
    }


    @GetMapping(path = "/category/{name}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable("name") String name) {
        return ResponseEntity.ok(productService.findByCategory(name));
    }


    @GetMapping(path = "/price/{price}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable("price") Double price) {
        return ResponseEntity.ok(productService.findByPriceLessThan(price));
    }

}
