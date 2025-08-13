package com.example.demo.dto;

import java.util.List;

import com.example.demo.entity.Customer;
import com.example.demo.entity.Order;
import com.example.demo.entity.OrderItem;
import com.example.demo.entity.Address;

public class PurchaseDTO {
   
	private Customer customer;
	private Address address;
	private Order order;
	private List<OrderItem> orderItem;
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public Order getOrder() {
		return order;
	}
	public void setOrder(Order order) {
		this.order = order;
	}
	public List<OrderItem> getOrderItem() {
		return orderItem;
	}
	public void setOrderItem(List<OrderItem> orderItem) {
		this.orderItem = orderItem;
	}
	
//	@Override
//	public String toString() {
//		return "PurchaseDTO [customer=" + customer + ", address=" + address + ", order=" + order
//				+ ", orderItem=" + orderItem + "]";
//	}
	
	
	
	
	
	



	
}
