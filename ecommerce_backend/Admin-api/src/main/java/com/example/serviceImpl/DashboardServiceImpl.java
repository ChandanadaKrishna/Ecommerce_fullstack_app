package com.example.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import com.example.dto.DashboardDto;
import com.example.repository.CustomerRepository;
import com.example.repository.OrderRepository;
import com.example.repository.ProductRepository;
import com.example.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {
	@Autowired
	private CustomerRepository customerRepository;
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	@Lazy
	private OrderRepository orderRepository;

	@Override
	public DashboardDto getDashboard() {
		DashboardDto d = new DashboardDto();
		d.setCustomerCount(customerRepository.count());
		d.setOrderCount(orderRepository.count());
		d.setProductCount(productRepository.count());
		d.setTotalAmount(orderRepository.findAmount());
		return d;
	}

}
