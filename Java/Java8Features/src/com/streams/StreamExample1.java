package com.streams;

import java.util.ArrayList;
import java.util.List;

public class StreamExample1 {

	public static void main(String[] args) {
		
		List<String> studentNames = new ArrayList<>();
		studentNames.add("Alpesh");
		studentNames.add("Dnyanesh");
		studentNames.add("Sagar");
		studentNames.add("Anjali");
		studentNames.add("Sakshi");
		studentNames.add("Nikita");
		studentNames.add("Vaibhavi");
	
//		for(String name:studentNames)
//		{
//			System.out.println(name);
//		}

		studentNames.stream().forEach(System.out::println);
	
	}

}
