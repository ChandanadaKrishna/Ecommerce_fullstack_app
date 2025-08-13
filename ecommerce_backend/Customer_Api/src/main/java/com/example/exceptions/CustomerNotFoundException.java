package com.example.exceptions;

import org.springframework.stereotype.Component;


public class CustomerNotFoundException extends RuntimeException{
   public CustomerNotFoundException(String str) {
	   super(str);
   }
}
