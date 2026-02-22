package com.fullstack.controller;


import com.fullstack.model.Customer;
import com.fullstack.payload.response.ApiResponse;
import com.fullstack.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping()
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
       return ResponseEntity.ok(customerService.createCustomer(customer));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id,@RequestBody Customer customer) {
        return ResponseEntity.ok(customerService.updateCustomer(id,customer));
    }


    @GetMapping
    public ResponseEntity<List<Customer>> findAllCustomers() throws Exception {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Customer>> search(@RequestParam String q) throws Exception {
        return ResponseEntity.ok(customerService.searchCustomers(q));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Customer deleted successfully");
        return ResponseEntity.ok(apiResponse);
    }

}
