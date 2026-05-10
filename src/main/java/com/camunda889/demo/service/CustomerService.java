package com.camunda889.demo.service;

import com.camunda889.demo.entity.Customer;
import com.camunda889.demo.exception.CustomerAlreadyExistsException;
import com.camunda889.demo.exception.CustomerNotFoundException;
import com.camunda889.demo.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerRepository customerRepository;

    @Transactional
    public Customer createCustomer(Customer customer) {
        log.info("Creating customer with customerNo: {}", customer.getCustomerNo());
        
        if (customerRepository.existsByCustomerNo(customer.getCustomerNo())) {
            throw new CustomerAlreadyExistsException(customer.getCustomerNo());
        }
        
        Customer savedCustomer = customerRepository.save(customer);
        log.info("Customer created successfully with ID: {}", savedCustomer.getId());
        return savedCustomer;
    }

    @Transactional(readOnly = true)
    public Customer getCustomerById(Long id) {
        log.info("Fetching customer with ID: {}", id);
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public Customer getCustomerByCustomerNo(String customerNo) {
        log.info("Fetching customer with customerNo: {}", customerNo);
        return customerRepository.findByCustomerNo(customerNo)
                .orElseThrow(() -> new CustomerNotFoundException(customerNo));
    }

    @Transactional(readOnly = true)
    public List<Customer> getAllCustomers() {
        log.info("Fetching all customers");
        return customerRepository.findAll();
    }

    @Transactional
    public Customer updateCustomer(Long id, Customer customerDetails) {
        log.info("Updating customer with ID: {}", id);
        
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
        
        if (!customer.getCustomerNo().equals(customerDetails.getCustomerNo()) 
                && customerRepository.existsByCustomerNo(customerDetails.getCustomerNo())) {
            throw new CustomerAlreadyExistsException(customerDetails.getCustomerNo());
        }
        
        customer.setCustomerNo(customerDetails.getCustomerNo());
        customer.setFirstName(customerDetails.getFirstName());
        customer.setLastName(customerDetails.getLastName());
        customer.setEmail(customerDetails.getEmail());
        customer.setPhone(customerDetails.getPhone());
        customer.setAddress(customerDetails.getAddress());
        customer.setStatus(customerDetails.getStatus());
        
        Customer updatedCustomer = customerRepository.save(customer);
        log.info("Customer updated successfully with ID: {}", updatedCustomer.getId());
        return updatedCustomer;
    }

    @Transactional
    public void deleteCustomer(Long id) {
        log.info("Deleting customer with ID: {}", id);
        
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
        
        customerRepository.delete(customer);
        log.info("Customer deleted successfully with ID: {}", id);
    }
}
