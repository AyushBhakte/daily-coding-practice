package com.example;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

	@Bean
	public Payment upiPayment() {
		return new UpiPayment();
	}
	
	@Bean
	public Payment cashPayment() {
		return new CashPayment();
	}
	
	
	@Bean
	public PaymentService paymentService(List<Payment>payment) {
		return new PaymentService(payment);
	}
	}
