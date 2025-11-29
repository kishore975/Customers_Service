package com.practice.Customers_Service.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
//import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient;

import com.practice.Customers_Service.config.CustomerFeign;
import com.practice.Customers_Service.model.Customers;
import com.practice.Customers_Service.model.Orders;
import com.practice.Customers_Service.repository.CustomersRepo;

@Service
public class CustomersServiceImpl implements CustomersService{
	
	private String OrdersByCId="http://ORDERS-SERVICE/api/orders/allbyCid/{cId}";
	
//	@Autowired
//	private RestTemplate restTemplate;
//  RestTemplate restTemplate= new RestTemplate();
	
//	@Autowired
//	private WebClient.Builder webClientBuilder;
//  WebClient webClient= WebClient.create();
	
	
	@Autowired
	CustomerFeign customerFeign;
		
	
	@Autowired
	private CustomersRepo customersRepo;

	@Override
	public Customers addCustomer(Customers customer) {
		return customersRepo.save(customer);
	}

	@Override
	public Customers updateCustomer(Customers customer) {
		return customersRepo.save(customer);
	}

	@Override
	public String deleteCustomer(int customerId) {
		customersRepo.deleteById(customerId);
		if(customersRepo.findById(customerId) != null)
		return "deleted.";
		else
		return "Failed to delete.";
	}

	@Override
	public Customers getCustomerById(int customerId) {
		return customersRepo.findById(customerId).orElseThrow(() -> new RuntimeException("No Record found with Id : "+customerId));
	}
	
	@Override
	public List<Customers> getCustomerByName(String name) {
		return customersRepo.findByCustomerName(name);
	}


	@Override
	public List<Customers> getAllCustomers() {
		return customersRepo.findAll();
	}

//	@Override
//	public List<Orders> getAllOrdersByCustomerId(int cId) {
//		ResponseEntity<Orders[]> resp= restTemplate.getForEntity(OrdersByCId, Orders[].class, cId);
//		Orders[] orders=resp.getBody();
//		return Arrays.asList(orders);
//	}
	
	
//	@Override
//	public List<Orders> getAllOrdersByCustomerId(int cId) {
//		Orders[] orders= webClientBuilder.build().get().uri(OrdersByCId, cId).retrieve().bodyToMono(Orders[].class).block();
//		return Arrays.asList(orders);
//	}

	
	@Override
	public List<Orders> getAllOrdersByCustomerId(int cId) {
		List<Orders> orders= customerFeign.getAllOrdersByCustId(cId);
		return orders;
	}
	
}
