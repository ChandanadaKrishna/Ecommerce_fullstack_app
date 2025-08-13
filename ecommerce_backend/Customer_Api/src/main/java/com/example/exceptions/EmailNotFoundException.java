package com.example.exceptions;

import org.springframework.stereotype.Component;


public class EmailNotFoundException extends RuntimeException{
	
	public EmailNotFoundException(String str) {
		super(str);
	}

}
