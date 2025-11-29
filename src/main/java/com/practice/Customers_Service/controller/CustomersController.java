package com.practice.Customers_Service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.Customers_Service.model.Customers;
import com.practice.Customers_Service.model.Orders;
import com.practice.Customers_Service.service.CustomersService;

@RestController
@RequestMapping("/api/customers")
public class CustomersController {
	
	@Autowired
	private CustomersService customersService;
	
	@GetMapping("/testing")
	public String doTest() {
		return "Tested";
	}
	
	@PostMapping("/adding")
	public ResponseEntity<Customers> addCustomer(@RequestBody Customers customer){
		return new ResponseEntity<Customers>(customersService.addCustomer(customer), HttpStatus.CREATED);
	}
	
	@PutMapping("/updating")
	public ResponseEntity<Customers> updateCustomer(@RequestBody Customers customer){
		return new ResponseEntity<Customers>(customersService.updateCustomer(customer), HttpStatus.OK);
	}
	
	@DeleteMapping("/deleting/{customerId}")
	public ResponseEntity<String> deleteCustomer(@PathVariable int customerId){
		return new ResponseEntity<String>(customersService.deleteCustomer(customerId), HttpStatus.OK);
	}
	
	@GetMapping("/getting/{custId}")
	public ResponseEntity<Customers> getCustomerById(@PathVariable int custId){
		return new ResponseEntity<Customers>(customersService.getCustomerById(custId), HttpStatus.OK);
	}
	
	@GetMapping("/getting/id/{name}")
	public ResponseEntity<List<Customers>> getAllCustomersByName(@PathVariable String name){
		return new ResponseEntity<List<Customers>>(customersService.getCustomerByName(name), HttpStatus.OK);
	}
	
	
	@GetMapping("/fetching/all")
	public ResponseEntity<List<Customers>> getAllCustomers(){
		return new ResponseEntity<List<Customers>>(customersService.getAllCustomers(), HttpStatus.OK);
	}
	
	@GetMapping("/allOrders/{cId}")
	public ResponseEntity<List<Orders>> getAllOrdersByCustomerId(@PathVariable int cId){
		return new ResponseEntity<List<Orders>>(customersService.getAllOrdersByCustomerId(cId), HttpStatus.OK);
	}

}
