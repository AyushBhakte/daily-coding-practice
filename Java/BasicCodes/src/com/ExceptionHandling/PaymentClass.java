package com.ExceptionHandling;

import java.util.Scanner;

public class PaymentClass {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the amount to withdrawal :");
		int amount = sc.nextInt();
		Withdrawal wd = new Withdrawal();
		try {
		wd.cashout(amount);
		}
		catch(InsufficientBalanceException exp)
		{
		System.out.println(exp.getMessage());
		}
	}
}