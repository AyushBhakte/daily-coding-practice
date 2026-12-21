package com.streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamExample6 {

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

//		for distint or not duplicate number
//		numbers.stream()
//		.distinct()
//			.forEach(System.out::println);
		
//		numbers.stream()
//		.collect(Collectors.toSet())
//			.forEach(System.out::println);
		
//		numbers.stream()
//		.sorted(Comparator.reverseOrder())
//		.limit(2)
//		.forEach(System.out::println);
		
//for sum
//		Integer sum = numbers.stream()
//			.reduce(0,(a,b) -> a+b);
//		System.out.println(sum);

		boolean bool = numbers.stream().anyMatch(a->a>=45);
		System.out.println(bool);
	}

}
