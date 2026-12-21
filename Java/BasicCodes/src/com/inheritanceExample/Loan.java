package com.inheritanceExample;

public class Loan extends Customer {
	String l_number = "Sbi2024251";
	int amount = 250000;
	String l_type = "thar";

	public void displayLoan() {
		System.out.println(l_number + " - " + amount);
		System.out.println(l_type);
	}
}
