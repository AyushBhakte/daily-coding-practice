package com.map.hashmap;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class HashMap2 {

	public static void main(String[] args) 
	{
		
		HashMap<Integer, String> students = new HashMap<>();		
		students.put(101, "Ayush");
		students.put(102, "Alpesh");
		students.put(103, "Ritesh");
		students.put(104, "Sagar");
		students.put(105, "Vaibhavi");
	
		Set<Entry<Integer,String>> entrySet = students.entrySet();
		for(Entry<Integer,String>entry:entrySet)
		{
			System.out.println(entry.getKey()+" "+entry.getValue());
		}
		
	}

}
