package com.example.entity;

import java.util.List;

import com.example.entity.Order;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
public class Customer {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer cid;
	private String  name;
	private String email;
    private Long phone;
    
    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Order> orders;
    
    
//    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
//    private List<Address> address;
    
	
public List<Order> getOrders() {
		return orders;
	}
	public void setOrders(List<Order> orders) {
		this.orders = orders;
	}
	//	public List<Address> getAddress() {
//		return address;
//	}
//	public void setAddress(List<Address> address) {
//		this.address = address;
//	}
	public Integer getCid() {
		return cid;
	}
	public void setCid(Integer cid) {
		this.cid = cid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getPhone() {
		return phone;
	}
	public void setPhone(Long phone) {
		this.phone = phone;
	}
//	@Override
//	public String toString() {
//		return "Customer [cid=" + cid + ", name=" + name + ", emial=" + emial + ", phone=" + phone + ", address="
//				+ address + "]";
//	}
//	@Override
//	public String toString() {
//		return "Customer [cid=" + cid + ", name=" + name + ", email=" + email + ", phone=" + phone + "]";
//	}
	@Override
	public String toString() {
		return "Customer [cid=" + cid + ", name=" + name + ", email=" + email + ", phone=" + phone + ", orders="
				+ orders + "]";
	}
	
}
