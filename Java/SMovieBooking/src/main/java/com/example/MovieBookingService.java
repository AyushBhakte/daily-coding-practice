package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
@Service
public class MovieBookingService {
	private final Payment payment;
	
	@Autowired
	public MovieBookingService(@Qualifier("upiPayment")Payment payment) {
	super();
	this.payment = payment;
	}
	
	@Value("${movie.name}")
	private String movieName;

	@Value("${movie.ticket-price}")
	private Integer price;

	@Value("${movie.theater}")
	private String theater;

	@Value("${movie.tickets}")
	private Integer tickets;
	
	
	public void bookTicket(String movieName,int tickets) {
		double ticketPrice = price;
		double totalAmount = ticketPrice * tickets;
		
		System.out.println("==========MOVIE TICKET BOOKING=========");
		System.out.println("Movie Name : "+movieName);
		System.out.println("No of Tickets : "+tickets);
		System.out.println("Ticket Price rs : "+ticketPrice);
		System.out.println("Total Amount rs : "+totalAmount);
		
		payment.pay(totalAmount);
		System.out.println("Movie Tickets Booked Successfully");
	}
	
	public void bookingInfo() {
		System.out.println("=======MOVIE BOOKING DETAILS=======");
		System.out.println("Movie : "+movieName);
		System.out.println("Theater : "+theater);
		System.out.println("Ticket : "+tickets);
		System.out.println("Price : "+price);
	    double totalAmount = price * tickets;
	    System.out.println("Total Amount Rs : " + totalAmount);
	}
	
}

	
