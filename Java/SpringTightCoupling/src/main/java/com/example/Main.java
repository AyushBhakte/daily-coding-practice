package com.example;

public class Main {

	public static void main(String[] args) {
		Payment upi = new UpiPayment();
		Payment cash = new CashPayment();
		PaymentService service = new PaymentService(cash);
		
		service.processPayment();
	}

}
