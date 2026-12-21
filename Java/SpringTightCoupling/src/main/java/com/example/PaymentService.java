package com.example;

public class PaymentService 
{
	private Payment payment;
	
//	public PaymentService(Payment payment) {
//		this.payment = payment;
//	}
	public void processPayment() {
		payment.pay();
	}
	public PaymentService(Payment payment) {
		this.payment = payment;
	}
	
}
