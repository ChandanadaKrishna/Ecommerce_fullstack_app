package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "shippingAddress")
public class Address {
       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
	   private Integer aid;
	   private String hno;
	   private String street;
	   private String city;
	   private String	state;
	   private Integer zipcode;
	   
	   @ManyToOne
	   @JoinColumn(name = "cid",nullable = false)
	   private Customer customer;
	public Integer getAid() {
		return aid;
	}
	public void setAid(Integer aid) {
		this.aid = aid;
	}
	public String getHno() {
		return hno;
	}
	public void setHno(String hno) {
		this.hno = hno;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public Integer getZipcode() {
		return zipcode;
	}
	public void setZipcode(Integer zipcode) {
		this.zipcode = zipcode;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
//	@Override
//	public String toString() {
//		return "Address [aid=" + aid + ", hno=" + hno + ", street=" + street + ", city=" + city + ", state=" + state
//				+ ", zipcode=" + zipcode + ", customer=" + customer + "]";
//	}
	@Override
	public String toString() {
		return "Address [aid=" + aid + ", hno=" + hno + ", street=" + street + ", city=" + city + ", state=" + state
				+ ", zipcode=" + zipcode + "]";
	}
	
	
	
	   
	   
}
