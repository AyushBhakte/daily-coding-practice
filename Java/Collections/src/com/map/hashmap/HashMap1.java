package com.map.hashmap;

import java.util.HashMap;

public class HashMap1 {

	public static void main(String[] args) 
	{
		HashMap<Integer, String> students = new HashMap<>();		
		students.put(101, "Ayush");
		students.put(102, "Alpesh");
		students.put(103, "Ritesh");
		students.put(104, "Sagar");
		students.put(105, "Vaibhavi");
	
		System.out.println(students);
		
		students.put(null, "Dummy Student");
		
		System.out.println(students);
		students.put(null, "Dummy1");
		System.out.println(students);

		
		students.put(107, null);
		students.put(106, null);
		System.out.println(students);

		students.put(102, "Sakshi");
		System.out.println(students);
	
		String studentName = students.get(103);
		System.out.println(studentName);
		
		boolean containsKey = students.containsKey(103);
		System.out.println(containsKey);
		
		boolean containsValue = students.containsValue("ayush");
		System.out.println(containsValue);
		
	}

}
