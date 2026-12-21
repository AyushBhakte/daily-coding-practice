package com.optional;

import java.util.Optional;

public class OptionalExample2 {

	public static void main(String[] args) {
		String str = "This is a string";
//		String str = null;//java.lang.NullPointerException		
		Optional<String> check = Optional.of(str);
		
		System.out.println(check);
		
		Optional<String> empty = Optional.empty();

		System.out.println(empty);
	
	}

}
