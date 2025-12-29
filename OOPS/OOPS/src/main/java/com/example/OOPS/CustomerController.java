package com.example.OOPS;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class CustomerController {

    @Autowired
    private CustomerService service;

    
    @PostMapping("/customers")
    public String addCustomer(@RequestBody Customer c) {
        service.addCustomer(c);
        return "Customer added successfully";
    }

    
    @GetMapping("/customers")
    public List<Customer> getCustomers() {
        return service.getAllCustomers();
    }

    
    @PutMapping("/customers/{id}")
    public String updateCustomer(@PathVariable int id, @RequestBody Customer c) {
        return service.updateCustomer(id, c)
                ? "Customer updated"
                : "Customer not found";
    }

    
    @DeleteMapping("/customers/{id}")
    public String deleteCustomer(@PathVariable int id) {
        return service.deleteCustomer(id)
                ? "Customer deleted"
                : "Customer not found";
    }
}
