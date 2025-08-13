package com.example.demo.dto;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Component
public class ExceptionInfo {
  
	private String exceptionCode;
	private String exceptionMeassage;
	private LocalDate exceptionDate;
	public String getExceptionCode() {
		return exceptionCode;
	}
	public void setExceptionCode(String exceptionCode) {
		this.exceptionCode = exceptionCode;
	}
	public String getExceptionMeassage() {
		return exceptionMeassage;
	}
	public void setExceptionMeassage(String exceptionMeassage) {
		this.exceptionMeassage = exceptionMeassage;
	}
	public LocalDate getExceptionDate() {
		return exceptionDate;
	}
	public void setExceptionDate(LocalDate exceptionDate) {
		this.exceptionDate = exceptionDate;
	}
	
	
}
