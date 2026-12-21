package com.methodrefrencing;

import java.util.function.Predicate;

class NumUtility{
	public static boolean isEven(int num) {
		
		return num % 2 == 0;
		
	}
}

public class StaticMethodRefrencing {

	public static void main(String[] args) 
	{
// 	static Method		
//	boolean check =	NumUtility.isEven(10);
//	System.out.println(check);

//	Using Lambda Expression
//	Predicate<Integer> check = (num) -> NumUtility.isEven(num);
//	boolean test = check.test(10);
//	System.out.println(test);
	
//	using method Referencing 		
	Predicate<Integer> check = NumUtility::isEven;
	boolean test = check.test(10);
	System.out.println(test);
	
	
	
	}

}
