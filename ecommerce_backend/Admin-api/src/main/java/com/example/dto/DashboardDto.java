package com.example.dto;

import java.math.BigDecimal;

public class DashboardDto {
   
	private Long customerCount;
	private Long productCount;
	private BigDecimal totalAmount;
	private Long orderCount;
	
	public Long getCustomerCount() {
		return customerCount;
	}
	public void setCustomerCount(Long customerCount) {
		this.customerCount = customerCount;
	}
	public Long getProductCount() {
		return productCount;
	}
	public void setProductCount(Long productCount) {
		this.productCount = productCount;
	}
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Long getOrderCount() {
		return orderCount;
	}
	public void setOrderCount(Long orderCount) {
		this.orderCount = orderCount;
	}
	
	
	
}
