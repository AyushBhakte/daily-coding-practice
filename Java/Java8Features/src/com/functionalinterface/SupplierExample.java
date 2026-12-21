package com.functionalinterface;

import java.util.function.Supplier;

public class SupplierExample {

	public static void main(String[] args) {
		Supplier<Integer> generateOtp = 
				()->{int otp = (int) ((Math.random()*9999)+10000);
		return otp;
		};
		
		System.out.println(generateOtp.get());
		
	}

}
