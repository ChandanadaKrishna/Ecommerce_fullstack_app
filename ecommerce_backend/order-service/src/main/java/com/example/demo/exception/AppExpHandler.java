package com.example.demo.exception;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.dto.ExceptionInfo;

@RestControllerAdvice
public class AppExpHandler {
    
	@ExceptionHandler(value = OrdersNotFoundException.class)
	public ResponseEntity<ExceptionInfo> handleOrdersNotFoundException(OrdersNotFoundException e){
		ExceptionInfo info=new ExceptionInfo();
		info.setExceptionCode("Exp001");
		info.setExceptionMeassage(e.getMessage());
		info.setExceptionDate(LocalDate.now());
		return new ResponseEntity<ExceptionInfo>(info,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(value = Exception.class)
	public ResponseEntity<ExceptionInfo> hanldeException(Exception e){
		ExceptionInfo info=new ExceptionInfo();
		info.setExceptionCode("Exp002");
		info.setExceptionMeassage(e.getMessage());
		info.setExceptionDate(LocalDate.now());
		return new ResponseEntity<ExceptionInfo>(info,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
