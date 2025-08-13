package com.example.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.example.entity.Customer;
import com.example.entity.OrderItem;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_tbl")
public class Order {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer orderId;
		private BigDecimal totalPrice;
		private Integer totalQuantity;
		private String status;
		private String email;
		private String razorpayOrderId;
		private String ordertrakingiId;
		@CreationTimestamp
		private Date creationDate;
		@UpdateTimestamp
		private Date updationDate;
		private LocalDate deliverydate;
		
		@OneToMany(mappedBy = "order",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
		private List<OrderItem> orderItem;
		
		@ManyToOne()
		@JoinColumn(name = "cid")
		private Customer customer;
		
		public Customer getCustomer() {
			return customer;
		}
		public void setCustomer(Customer customer) {
			this.customer = customer;
		}
		public String getOrdertrakingiId() {
			return ordertrakingiId;
		}
		public void setOrdertrakingiId(String ordertrakingiId) {
			this.ordertrakingiId = ordertrakingiId;
		}
		public List<OrderItem> getOrderItem() {
			return orderItem;
		}
		public void setOrderItem(List<OrderItem> orderItem) {
			this.orderItem = orderItem;
		}

		public Integer getOrderId() {
			return orderId;
		}
		public void setOrderId(Integer orderId) {
			this.orderId = orderId;
		}
		public BigDecimal getTotalPrice() {
			return totalPrice;
		}
		public void setTotalPrice(BigDecimal totalPrice) {
			this.totalPrice = totalPrice;
		}
		public Integer getTotalQuantity() {
			return totalQuantity;
		}
		public void setTotalQuantity(Integer totalQuantity) {
			this.totalQuantity = totalQuantity;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public String getRazorpayOrderId() {
			return razorpayOrderId;
		}
		public void setRazorpayOrderId(String razorpayOrderId) {
			this.razorpayOrderId = razorpayOrderId;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public Date getCreationDate() {
			return creationDate;
		}
		public void setCreationDate(Date creationDate) {
			this.creationDate = creationDate;
		}
		public Date getUpdationDate() {
			return updationDate;
		}
		public void setUpdationDate(Date updationDate) {
			this.updationDate = updationDate;
		}
		public LocalDate getDeliverydate() {
			return deliverydate;
		}
		public void setDeliverydate(LocalDate deliverydate) {
			this.deliverydate = deliverydate;
		}
		@Override
		public String toString() {
			return "Order [orderId=" + orderId + ", totalPrice=" + totalPrice + ", totalQuantity=" + totalQuantity
					+ ", status=" + status + ", email=" + email + ", razorpayOrderId=" + razorpayOrderId
					+ ", ordertrakingiId=" + ordertrakingiId + ", creationDate=" + creationDate + ", updationDate="
					+ updationDate + ", deliverydate=" + deliverydate + ", orderItem=" + orderItem + ", customer="
					+ customer + "]";
		}
}
