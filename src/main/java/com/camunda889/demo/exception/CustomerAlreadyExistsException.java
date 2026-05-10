package com.camunda889.demo.exception;

public class CustomerAlreadyExistsException extends RuntimeException {

    public CustomerAlreadyExistsException(String customerNo) {
        super("Customer with customer number '" + customerNo + "' already exists");
    }

    public CustomerAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}
