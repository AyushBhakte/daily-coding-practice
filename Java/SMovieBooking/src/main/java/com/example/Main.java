package com.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context = 
				new AnnotationConfigApplicationContext(AppConfig.class);
		
		MovieBookingService movieBookingService = context.getBean(MovieBookingService.class);
		//movieBookingService.bookTicket("Jailer 2",2);
		
	//	context.getBean(Payment.class);
	
		movieBookingService.bookingInfo();
		
		context.close();
	}

}
