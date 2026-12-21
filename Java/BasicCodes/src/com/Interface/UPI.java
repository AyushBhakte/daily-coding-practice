package com.Interface;

public class UPI implements Payment
{
	public void type()
	{
		System.out.println("PAYMENT PROCESSED THROUGH UPI");
	}
	public void disbursedAmount(int amount) {
		System.out.println("Transferred Amount : "+ amount);
	}
}
