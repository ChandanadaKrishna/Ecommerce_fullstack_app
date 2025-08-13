package com.example.dto;

import java.time.LocalDate;
import java.util.Date;

public class ResponseDto {
  
	private String email;
	private LocalDate startdate;
	private LocalDate enddate;
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public LocalDate getStartdate() {
		return startdate;
	}
	public void setStartdate(LocalDate startdate) {
		this.startdate = startdate;
	}
	public LocalDate getEnddate() {
		return enddate;
	}
	public void setEnddate(LocalDate enddate) {
		this.enddate = enddate;
	}
	
}
