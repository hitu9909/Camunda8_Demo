package com.camunda889.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/illegal-argument")
    public void testIllegalArgumentException() {
        throw new IllegalArgumentException("Invalid argument provided");
    }

    @GetMapping("/runtime-exception")
    public void testRuntimeException() {
        throw new RuntimeException("Runtime error occurred");
    }

    @GetMapping("/generic-exception")
    public void testGenericException() throws Exception {
        throw new Exception("Generic exception occurred");
    }
}
