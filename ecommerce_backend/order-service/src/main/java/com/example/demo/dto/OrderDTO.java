package com.example.demo.dto;

import java.math.BigDecimal;

public class OrderDTO {
    
	private BigDecimal totalPrice;
	private Integer totalQuantity;
	
	
	public BigDecimal getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(BigDecimal totalPrice) {
		this.totalPrice = totalPrice;
	}
	public Integer getTotalQuantity() {
		return totalQuantity;
	}
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}
	
	
	
}
