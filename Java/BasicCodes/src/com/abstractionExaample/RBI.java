package com.abstractionExaample;

public abstract class RBI 
{
	//variable
	String firstGoverner = "sir osborne smith";

	//Constructor
	public RBI()
	{
		System.out.println("FULL from of RBI - Resreve Bank of India");
	}
	
	//this is abstract method
	public abstract void office(String head,String governer);
	
	//normal method
	public void display()
	{
		System.out.println("THIS IS DISPLAY OF RBI ");
		System.out.println("First fovernor - "+firstGoverner);
	}
	
	//static method
	public static void bestBankofRBI(String bank) {
		System.out.println("BEST BANK OF RBI: "+bank);
	}
}
