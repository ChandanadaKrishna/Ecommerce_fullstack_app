package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.OrderResponse;
import com.example.demo.dto.PurchaseDTO;
import com.example.demo.dto.paymentPayloadDTO;
import com.example.demo.entity.Order;
import com.example.demo.exception.OrdersNotFoundException;
import com.example.demo.service.OrderService;
import com.example.demo.serviceImpl.OrderServiceImpl;

@RestController
@CrossOrigin("http://localhost:3000")
@RequestMapping("/orders")
public class OrderController {
	@Autowired
	private OrderService orderService;
	
     @PostMapping("/create-order")
	public ResponseEntity<OrderResponse> orderCreate(@RequestBody PurchaseDTO purchaseDTO) throws Exception{
    	 System.out.println(purchaseDTO);
    	 orderService.savedata(purchaseDTO);
    	 if (purchaseDTO.getOrder() == null) {
    	        throw new IllegalArgumentException("OrderDTO cannot be null");
    	    }
    	 OrderResponse createOrder = orderService.createOrder(purchaseDTO);
		  return new ResponseEntity<OrderResponse>(createOrder,HttpStatus.OK);
	}
     
     @PostMapping("/payment-verify")
     public Order updatePayment(@RequestBody paymentPayloadDTO payloadDTO) {
    	  Order updatePaymentStatus = orderService.updatePaymentStatus(payloadDTO);
    	  return updatePaymentStatus;
     }
     
     @GetMapping("/getOrderDetails/{email}")
     public ResponseEntity<List<Order>> getOrderDetails(@PathVariable String email){
    	 List<Order> orders = orderService.getOrders(email); 
    	 if(orders.isEmpty()) {
    		 throw new OrdersNotFoundException("no orders found");
    	 }
    	 return new ResponseEntity<List<Order>>(orders,HttpStatus.OK);
     }
     
     
}
