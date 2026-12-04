package com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Customer;
import com.repository.CustomerRepository;
import com.service.CustomerService;
@Service
public class CustomerServiceImpl implements   CustomerService{

	  @Autowired
	    private CustomerRepository customerRepository;

	    @Override
	    public Customer saveCustomer(Customer customer) {
	        return customerRepository.save(customer);
	    }
	    @Override
	    public List<Customer> getAllCustomers() {
	        return customerRepository.findAll();
	    }

	    @Override
	    public Customer getCustomerById(Integer id) {
	        return customerRepository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException("Customer not found with id: " + id));
	    }
	    @Override
	    public Customer updateCustomer(Integer id, Customer customer) {

	        Customer existingCustomer = customerRepository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException("Customer not found with id: " + id));

	        return customerRepository.save(existingCustomer);
	    
	    }
	    @Override
	    public void deleteCustomer(Integer id) {
	        customerRepository.deleteById(id);
	    }
}
