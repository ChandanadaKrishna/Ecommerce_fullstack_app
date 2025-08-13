package com.example.service;

import com.example.entity.Order;

public interface InvoiceGenerator {
	public String  invoiceGenerate(Order order);
}
