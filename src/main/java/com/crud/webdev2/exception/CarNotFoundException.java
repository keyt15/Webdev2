package com.crud.webdev2.exception;

public class CarNotFoundException extends RuntimeException {
    public CarNotFoundException(String resource, Long id) {
        super(resource + " with ID " + id + " not found.");
    }
}