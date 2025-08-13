package com.example.serviceImpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Order;
import com.example.repository.OrderRepository;
import com.example.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService{
	@Autowired
	private OrderRepository orderRepository;

	@Override
	public List<Order> getDeliveryOrders() {
		List<Order> byDeliverydate = orderRepository.findByDeliverydate(LocalDate.now());
		return byDeliverydate;
	}
    
	
}
