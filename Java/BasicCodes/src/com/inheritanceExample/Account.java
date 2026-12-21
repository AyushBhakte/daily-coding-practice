package com.inheritanceExample;

public class Account extends Customer {
	String acc_type = "saving";
	long acc_number = 515012000;
	double balance = 101.201;

	public void daiplayAccount() {
		System.out.println(acc_type + " - " + acc_number);
		System.out.println("balance - " + balance);
	}
}
