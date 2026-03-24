package com.demo.spring.exceptions;

public class ProductExistsException extends ProductResourceException {
    public ProductExistsException(String message) {
        super(message);
    }
}
