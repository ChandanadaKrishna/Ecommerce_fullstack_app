package com.example.exceptions;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.dto.ExpInfo;

@RestControllerAdvice
public class AppExpHandler {
    @ExceptionHandler(value = CustomerNotFoundException.class)
	public ResponseEntity<ExpInfo> hanldeCustomerNotFoundException(CustomerNotFoundException e){
		ExpInfo info=new ExpInfo();
		info.setEpCode("exp001");
		info.setExpMessage(e.getMessage());
		info.setExpDate(LocalDate.now());
		return new ResponseEntity<ExpInfo>(info,HttpStatus.BAD_REQUEST);
	}
    @ExceptionHandler(value = EmailNotFoundException.class)
   	public ResponseEntity<ExpInfo> hanldeEmailNotFoundException(EmailNotFoundException e){
   		ExpInfo info=new ExpInfo();
   		info.setEpCode("exp001");
   		info.setExpMessage(e.getMessage());
   		info.setExpDate(LocalDate.now());
   		return new ResponseEntity<ExpInfo>(info,HttpStatus.BAD_REQUEST);
   	}
    
    @ExceptionHandler(value = Exception.class)
   	public ResponseEntity<ExpInfo> hanldeException(Exception e){
   		ExpInfo info=new ExpInfo();
   		info.setEpCode("exp002");
   		info.setExpMessage(e.getMessage());
   		info.setExpDate(LocalDate.now());
   		return new ResponseEntity<ExpInfo>(info,HttpStatus.INTERNAL_SERVER_ERROR);
   	}
}
