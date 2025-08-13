package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.ResponseDto;
import com.example.Exception.OrdersNotFoundException;
import com.example.dto.DashboardDto;
import com.example.entity.Order;
import com.example.serviceImpl.DashboardServiceImpl;
import com.example.serviceImpl.FilterServiceImpl;
@CrossOrigin("http://localhost:3000")
@RestController
@RequestMapping("/admin")
public class AdminController {
   
	@Autowired
	private DashboardServiceImpl dashboardService;
	@Autowired
	private FilterServiceImpl filterService;
	
	@GetMapping("/getdashboard")
	public ResponseEntity<DashboardDto> getDashboardData(){
		DashboardDto dashboard1 = dashboardService.getDashboard();
		return new ResponseEntity<DashboardDto>(dashboard1,HttpStatus.OK);
		}
	
	@PostMapping("/filterOrders")
	public ResponseEntity<List<Order>> getFilterOrders(@RequestBody ResponseDto responseDto){
		List<Order> list = filterService.getFilter(responseDto);
		if(list.isEmpty()) {
			throw new OrdersNotFoundException("orders not found");
		}
		return new ResponseEntity<List<Order>>(list,HttpStatus.OK);
	}
}
