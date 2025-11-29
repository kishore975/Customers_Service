package com.practice.Customers_Service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.practice.Customers_Service.model.Customers;

@Repository
public interface CustomersRepo extends JpaRepository<Customers, Integer> {
	
	public List<Customers> findByCustomerName(String cName);

}
