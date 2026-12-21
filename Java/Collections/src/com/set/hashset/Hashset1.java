package com.set.hashset;

import java.util.HashSet;

public class Hashset1 {

	public static void main(String[] args) 
	{
		HashSet<String> set = new HashSet<>();
		set.add("Pani Puri");
		set.add("Kacchi Dabeli");
		set.add("Momos");
		set.add("Vada pav");
		set.add("Loni Spunch Dosa");
		System.out.println(set);
		
		
		set.add("Pani Puri");
		System.out.println(set);
		//it doesn't add any value because set does allow duplicate value 
		
		set.add(null);
		System.out.println(set);
		//it only add one null value
		
		set.add(null);
		System.out.println(set);
		//it does add two or more null value 
		
		boolean b = set.add("Pani Puri");
		System.out.println("Boolean Value "+b);
		//it gave false 
		
	}

}
