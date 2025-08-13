package com.example.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer>{
	public Customer findByEmail(String email);
	
	public Customer findByEmailAndPassword(String email,String password);
}
