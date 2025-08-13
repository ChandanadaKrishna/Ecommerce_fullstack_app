package com.example.demo.dto;

public class paymentPayloadDTO {
   
	private String razorpaysignature;
	private String razorpayorderid;
	private String razorpaypaymentid;
	public String getRazorpaysignature() {
		return razorpaysignature;
	}
	public void setRazorpaysignature(String razorpaysignature) {
		this.razorpaysignature = razorpaysignature;
	}
	public String getRazorpayorderid() {
		return razorpayorderid;
	}
	public void setRazorpayorderid(String razorpayorderid) {
		this.razorpayorderid = razorpayorderid;
	}
	public String getRazorpaypaymentid() {
		return razorpaypaymentid;
	}
	public void setRazorpaypaymentid(String razorpaypaymentid) {
		this.razorpaypaymentid = razorpaypaymentid;
	}
	
}
