package com.example.dto;

import java.time.LocalDate;

public class ExpInfo {
    private String epCode;
    private String expMessage;
    private LocalDate expDate;
    
	public String getEpCode() {
		return epCode;
	}
	public void setEpCode(String epCode) {
		this.epCode = epCode;
	}
	public String getExpMessage() {
		return expMessage;
	}
	public void setExpMessage(String expMessage) {
		this.expMessage = expMessage;
	}
	public LocalDate getExpDate() {
		return expDate;
	}
	public void setExpDate(LocalDate expDate) {
		this.expDate = expDate;
	}
    
    
}
