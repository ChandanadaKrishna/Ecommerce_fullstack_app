package com.example.demo.exception;

import org.springframework.stereotype.Component;


public class OrdersNotFoundException extends RuntimeException{
	public OrdersNotFoundException(String str) {
		super(str);
	}

}
