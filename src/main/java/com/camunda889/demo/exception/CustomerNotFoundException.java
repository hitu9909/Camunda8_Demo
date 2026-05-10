package com.camunda889.demo.exception;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(String customerNo) {
        super("Customer with customer number '" + customerNo + "' not found");
    }

    public CustomerNotFoundException(Long id) {
        super("Customer with ID '" + id + "' not found");
    }

    public CustomerNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
