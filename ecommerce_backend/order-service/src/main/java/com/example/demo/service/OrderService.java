package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.OrderResponse;
import com.example.demo.dto.PurchaseDTO;
import com.example.demo.dto.paymentPayloadDTO;
import com.example.demo.entity.Order;

public interface OrderService {
	public OrderResponse createOrder(PurchaseDTO purchaseDTO) throws Exception;

	public Order updatePaymentStatus(paymentPayloadDTO payloadDTO);

	public void savedata(PurchaseDTO purchaseDTO);

	public List<Order> getOrders(String email);
}
