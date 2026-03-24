package com.demo.spring.exceptions;

public class ProductResourceException extends RuntimeException {
    public ProductResourceException(String message) {
        super(message);
    }
}
