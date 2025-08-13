package com.example.demo.feignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.demo.dto.CustomerDTO;
import com.example.demo.entity.Customer;



@FeignClient (name="Customer-Api")
public interface CustomerFeignClient {
	
    @PostMapping("/customer/register")
	public ResponseEntity<Customer> createCustomer(@RequestBody CustomerDTO customerDTO);
}
