package com.ExceptionHandling;

public class Withdrawal 
	{
		int balance = 400;
		public void cashout(int amount)throws InsufficientBalanceException
		{
			if(amount > balance)
			{
				throw new InsufficientBalanceException("paisa Sampla");
			}
			else {
				balance = balance - amount;
				System.out.println("The Final Amount left is : "+balance);
				
			}	
		}
	}
