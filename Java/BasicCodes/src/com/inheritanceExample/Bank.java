package com.inheritanceExample;

public class Bank {
	String name = "SBI";
	String branch = "Nagpur";
	String ifsc = "SBI0000123";

	public void displayBank() {
		System.out.println(name + " " + branch);
		System.out.println(ifsc);
	}

}
