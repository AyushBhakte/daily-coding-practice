package com.optional;

import java.util.Optional;

public class OptionalExample5 {

	public static void main(String[] args) 
	{
		String dbConnection = "DB CONNECTION SUCCESSFULL";
//		String dbConnection = null;
		
		Optional<String> opt = Optional.ofNullable(dbConnection);
		
		String str2 =
				opt.orElseThrow
				(()-> new IllegalArgumentException("DB NOT CONNECTED"));
		
		System.out.println(str2);
	}

}
