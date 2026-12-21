package com.functionalinterface;

import java.util.function.Function;

public class FunctionExample {

	public static void main(String[] args) {
		Function<Double,Double> currencyCoverter = (usd)->usd*95.82;
		Double usd=2.2;
		System.out.println("2.2 USD in INR is : "+currencyCoverter.apply(usd));
	
	
	}

}

//Assignment
//Write a code to print the employee who are having 
//higher or equal rating to 4 and give them 10% bonus of there salaries.

