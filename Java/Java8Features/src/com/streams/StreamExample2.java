package com.streams;

import java.util.ArrayList;
import java.util.List;

public class StreamExample2 {

	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>();
		numbers.add(4);
		numbers.add(2);
		numbers.add(37);
		numbers.add(1);
		numbers.add(45);
		numbers.add(67);
		numbers.add(83);
		numbers.add(99);
		numbers.add(75);
		numbers.add(21);
		
//		for(Integer integer:numbers)
//		{
//			if(integer % 2 == 0 )
//			{
//				System.out.println(integer +" is Even");
//			}
//		}		
//		else {
//			System.out.println(integer +" is odd");
//			
//		}
//	}
	
// for even number :- 
//		numbers.stream().filter(num -> num%2 == 0).forEach(System.out::println);

// for count :- 		
//	long count = numbers.stream()
//			.filter(num -> num%2 == 0)
//			.count();
//	System.out.println(count);			

	System.out.println("---------Start--------");
	long count = numbers.stream()
			.filter(num -> num%2 == 0).count();
	System.out.println(count);
	System.out.println("---------End--------");
	
	System.out.println(numbers);
	
	}

}
