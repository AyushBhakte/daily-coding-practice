package com.example;

import org.springframework.stereotype.Component;

@Component
public class UpiPayment implements Payment 
{
	@Override
	public void pay(double amount) 
	{
		System.out.println("Processing Upi Payment....");
		System.out.println("Amount Paid Through Upi is : Rs"+amount);
	}
}
