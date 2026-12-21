package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamExample4 {

	public static void main(String[] args) {

		//create one list and perform all three operations
		//forEach used to print elements
		//filter and count 
		//map and collect
		
		List<Integer> numbers = new ArrayList<>();
		
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		numbers.add(6);
		numbers.add(4);
		numbers.add(5);
		numbers.add(7);
		numbers.add(9);
		numbers.add(8);
		numbers.add(10);
		
//		// print all elements
//		numbers.stream().forEach(System.out::println);
//		
//		// count numbet grater than 5
//		long count = numbers.stream()
//				.filter(n->n>5)
//				.count();
//		
//		System.out.println("Count of number greater than 5:- "+count);
//		
//		// Multiply each number by 2
//		List<Integer> modified = numbers.stream()
//				.map(n->n*2)
//				.collect(Collectors.toList());
//		System.out.println(" Modified list :- ");
//		modified.forEach(System.out::println);
//	
		
		numbers.stream()
		.filter(n->n>5)
		.map(n->n*2)
		.collect(Collectors.toList())
		.forEach(System.out::println);
		
		
	}

}
