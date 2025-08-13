package com.example.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer>{
       
//	@Query(value = "select from order where deliverydate = :deleverDate",nativeQuery = false)
	public List<Order> findByDeliverydate(LocalDate deleverDate);
}
