package com.example.Exception;

import org.springframework.stereotype.Component;


public class OrdersNotFoundException extends RuntimeException{
   
	public OrdersNotFoundException(String str) {
		super(str);
	}
}
