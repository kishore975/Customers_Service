package com.practice.Customers_Service.service;

import java.util.List;

import com.practice.Customers_Service.model.Customers;
import com.practice.Customers_Service.model.Orders;

public interface CustomersService {
	
	public Customers addCustomer(Customers customer);
	
	public Customers updateCustomer(Customers customer);
	
	public String deleteCustomer(int customerId);
	
	public Customers getCustomerById(int customerId);
	
	public List<Customers> getCustomerByName(String name);
	
	public List<Customers> getAllCustomers();
	
	public List<Orders> getAllOrdersByCustomerId(int cId);
	

}
