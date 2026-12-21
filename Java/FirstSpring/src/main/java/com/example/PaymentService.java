package com.example;

import java.util.List;

public class PaymentService {
	
	private final List<Payment> payment;
	
	public PaymentService(List<Payment> payment2) {
		super();
		this.payment = payment2;
	}
	public void processPayment() {
		for(Payment payment : payment)
		System.out.println("Intiating Payment");
	//	payment.pay();
		System.out.println("Payment Completed");
	}
	
}
