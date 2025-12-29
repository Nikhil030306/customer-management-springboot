package com.example.OOPS;

import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private List<Customer> customers = new ArrayList<>();

    
    public void addCustomer(Customer c) {
        customers.add(c);
    }

 
    public List<Customer> getAllCustomers() {
        return customers;
    }

    
    public boolean updateCustomer(int id, Customer updated) {
        for (Customer c : customers) {
            if (c.getId() == id) {
                c.setName(updated.getName());
                c.setAddress(updated.getAddress());
                return true;
            }
        }
        return false;
    }

    
    public boolean deleteCustomer(int id) {
        return customers.removeIf(c -> c.getId() == id);
    }
}
