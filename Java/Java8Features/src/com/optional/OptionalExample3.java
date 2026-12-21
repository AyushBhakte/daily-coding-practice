package com.optional;

import java.util.Optional;

public class OptionalExample3 {

	public static void main(String[] args) 
	{	
//		Optional<String> optnl = Optional.ofNullable(null); no data available
//		Optional<String> optnl = Optional.of(null);java.lang.NullPointerException
		Optional<String> optnl = Optional.of("Sagar");// Sagar
		
		if(optnl.isPresent())
		{
			System.out.println(optnl.get());
		}
		else {
			System.out.println("No data available");
		}
		System.out.println(optnl.isPresent());//true
		System.out.println(optnl.isEmpty());//false
	}
}
