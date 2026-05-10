package com.camunda889.demo.controllers;

import com.camunda889.demo.entity.Customer;
import com.camunda889.demo.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Customer Management", description = "APIs for managing customer information")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @Operation(summary = "Create a new customer", description = "Creates a new customer record in the database")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Customer created successfully"),
        @ApiResponse(responseCode = "409", description = "Customer with the given customer number already exists"),
        @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<GenericResponse<Customer>> createCustomer(
            @Parameter(description = "Customer details to create", required = true)
            @Valid @RequestBody Customer customer) {
        log.info("POST /api/customers - Creating customer with customerNo: {}", customer.getCustomerNo());
        Customer createdCustomer = customerService.createCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(new GenericResponse<>(createdCustomer));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get customer by ID", description = "Retrieves a customer by their database ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Customer found"),
        @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    public ResponseEntity<GenericResponse<Customer>> getCustomerById(
            @Parameter(description = "Customer ID", required = true)
            @PathVariable Long id) {
        log.info("GET /api/customers/{} - Fetching customer", id);
        Customer customer = customerService.getCustomerById(id);
        return ResponseEntity.ok(new GenericResponse<>(customer));
    }

    @GetMapping("/customer-no/{customerNo}")
    @Operation(summary = "Get customer by customer number", description = "Retrieves a customer by their customer number")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Customer found"),
        @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    public ResponseEntity<GenericResponse<Customer>> getCustomerByCustomerNo(
            @Parameter(description = "Customer number", required = true)
            @PathVariable String customerNo) {
        log.info("GET /api/customers/customer-no/{} - Fetching customer", customerNo);
        Customer customer = customerService.getCustomerByCustomerNo(customerNo);
        return ResponseEntity.ok(new GenericResponse<>(customer));
    }

    @GetMapping
    @Operation(summary = "Get all customers", description = "Retrieves a list of all customers")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Customers retrieved successfully")
    })
    public ResponseEntity<GenericResponse<List<Customer>>> getAllCustomers() {
        log.info("GET /api/customers - Fetching all customers");
        List<Customer> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(new GenericResponse<>(customers));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update customer", description = "Updates an existing customer's information")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Customer updated successfully"),
        @ApiResponse(responseCode = "404", description = "Customer not found"),
        @ApiResponse(responseCode = "409", description = "Customer number already exists"),
        @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<GenericResponse<Customer>> updateCustomer(
            @Parameter(description = "Customer ID", required = true)
            @PathVariable Long id,
            @Parameter(description = "Updated customer details", required = true)
            @Valid @RequestBody Customer customerDetails) {
        log.info("PUT /api/customers/{} - Updating customer", id);
        Customer updatedCustomer = customerService.updateCustomer(id, customerDetails);
        return ResponseEntity.ok(new GenericResponse<>(updatedCustomer));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete customer", description = "Deletes a customer by their ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Customer deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    public ResponseEntity<Void> deleteCustomer(
            @Parameter(description = "Customer ID", required = true)
            @PathVariable Long id) {
        log.info("DELETE /api/customers/{} - Deleting customer", id);
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
}
