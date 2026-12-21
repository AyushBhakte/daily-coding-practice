package com.methodrefrencing;

import java.util.function.Predicate;

public class InstanceArbitraryObjectMethodReference {

	public static void main(String[] args) 
	{
		
		// Using lambda Exp
//		Predicate<String> check = (str) -> str.isEmpty();
//		System.out.println
//		("Check String is Empty or not"+check.test("Sandesh"));
	
		
		Predicate<String> check = String::isEmpty;
		boolean test = check.test("Sandesh");
		System.out.println
		("Check String is Empty or not"+test);
	
	}

}
