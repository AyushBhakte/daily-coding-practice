package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamExample3 {

	public static void main(String[] args) 
	{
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
		
//		List<Integer> modifiedNumbers = numbers.stream()
//		.map(num->num+2)
//		.collect(Collectors.toList());
//	
//		System.out.println(modifiedNumbers);
//		System.out.println(numbers);

		numbers.stream()
		.map(num->num+2)
		.forEach(System.out::println);
	}

}
