package com.service;

import java.util.List;

import com.entity.Customer;

public interface CustomerService {

	Customer saveCustomer(Customer customer);

	List<Customer> getAllCustomers();

	Customer getCustomerById(Integer id);

	Customer updateCustomer(Integer id, Customer customer);

	void deleteCustomer(Integer id);

}
