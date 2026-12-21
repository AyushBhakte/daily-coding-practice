package com.example.entity;

import java.time.LocalDate;

public class Booking {
	private Integer bookingId;
	private LocalDate bookingDate;
	private Integer seats;
	private Double totalAmount;
	
	private Customer customer;
	private Movies movie;
	
	
	public Booking(LocalDate bookingDate, Integer seats, Double totalAmount, Customer customer,
			Movies movie) {
		super();
		this.bookingId = bookingId;
		this.bookingDate = bookingDate;
		this.seats = seats;
		this.totalAmount = totalAmount;
		this.customer = customer;
		this.movie = movie;
	}
	public Booking() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getBookingId() {
		return bookingId;
	}
	public void setBookingId(Integer bookingId) {
		this.bookingId = bookingId;
	}
	public LocalDate getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}
	public Integer getSeats() {
		return seats;
	}
	public void setSeats(Integer seats) {
		this.seats = seats;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Movies getMovie() {
		return movie;
	}
	public void setMovie(Movies movie) {
		this.movie = movie;
	}
//	@Override
//	public String toString() {
//		return "Booking [bookingId=" + bookingId + ", bookingDate=" + bookingDate + ", seats=" + seats
//				+ ", totalAmount=" + totalAmount + ", customer=" + customer + ", movie=" + movie + "]";
//	}
	
	@Override
	public String toString() {
	    return "Booking [bookingId=" + bookingId
	            + ", bookingDate=" + bookingDate
	            + ", seats=" + seats
	            + ", totalAmount=" + totalAmount + "]";
	}
	
}
