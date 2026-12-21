package com.functionalinterface;
import java.util.Scanner;
import java.util.function.Predicate;
public class PredicateExample {

	public static void main(String[] args) 
	{
		Predicate<Double> amountCheck = (amount)->amount>5000.00;
		
//		Double amount1 = 7500.00;
//		Double amount2 = 4500.00;
//		System.out.println("Is amount is greater than 5k : "+amountCheck.test(amount1));
//		System.out.println("Is amount is greater than 5k : "+amountCheck.test(amount2));

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Amount to check");
		Double amount = sc.nextDouble();
		System.out.println
		("Is amount is greater than 5k : "+amountCheck.test(amount));
		sc.close();
		
	}

}
