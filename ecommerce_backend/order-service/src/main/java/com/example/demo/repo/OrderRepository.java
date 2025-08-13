package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.demo.entity.Order;


public interface OrderRepository extends JpaRepository<Order, Integer>{
   public Order findByRazorpayOrderId(String razorpayorderid);
   
   public List<Order> findByEmail(String email);
}
