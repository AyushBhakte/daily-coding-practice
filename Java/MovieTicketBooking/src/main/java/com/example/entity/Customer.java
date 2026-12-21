package com.example.entity;

import java.util.List;

public class Customer 
{
	private Integer customerId;
	private String customerName;
	private String email;
	private String city;
	
	private List<Booking> bookings;

	public Customer(String customerName, String email, String city) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.email = email;
		this.city = city;
		this.bookings = bookings;
	}

	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}

//	@Override
//	public String toString() {
//		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", email=" + email + ", city="
//				+ city + ", bookings=" + bookings + "]";
//	}
//	
	
	@Override
	public String toString() {
	    return "Customer [customerId=" + customerId
	            + ", customerName=" + customerName
	            + ", email=" + email
	            + ", city=" + city + "]";
	}
}
