package com.practice.Customers_Service.config;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.practice.Customers_Service.model.Orders;

//@FeignClient(url = "http://localhost:8088",value = "orders-service", path ="/api/order")
@FeignClient(name = "ORDERS-SERVICE", path ="/api/orders")
public interface CustomerFeign {
	
	@GetMapping("/allbyCid/{cId}")
	List<Orders> getAllOrdersByCustId(@PathVariable int cId);
	
}
