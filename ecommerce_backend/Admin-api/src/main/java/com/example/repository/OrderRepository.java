package com.example.repository;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import com.example.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer>,JpaSpecificationExecutor<Order>{
   @Query(value = "select sum(total_price) from order_tbl",nativeQuery = true)
	public BigDecimal findAmount();
}
