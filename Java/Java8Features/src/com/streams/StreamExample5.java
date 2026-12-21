package com.streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamExample5 {

	public static void main(String[] args) {
//		List<Integer> numbers = new ArrayList<>();
		Set<Integer> numbers = new HashSet<>();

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
		
//		numbers.stream().sorted().forEach(System.out::println);
		
//		numbers.stream()
//		.sorted(Comparator.reverseOrder())
//		.forEach(System.out::println);

//		Set<Integer> sortedset = new HashSet<>();
		numbers.stream()
		.sorted(Comparator.reverseOrder())
		.collect(Collectors.toSet());
	}

}
