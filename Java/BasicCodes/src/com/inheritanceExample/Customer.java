package com.inheritanceExample;

public class Customer extends Bank {
	String c_name = "Ayush Bhakte";
	int c_age = 25;
	String c_address = "Nagpur";

	public void displayCustomer() {
		System.out.println(c_name + " " + c_age + " " + c_address);
	}
}
