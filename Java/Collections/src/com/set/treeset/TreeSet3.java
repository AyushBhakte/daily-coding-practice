package com.set.treeset;

import java.util.Collections;
import java.util.TreeSet;

public class TreeSet3 {

	public static void main(String[] args) 
	{
		TreeSet <Integer> ts = new TreeSet<>(Collections.reverseOrder());
		ts.add(30);
		ts.add(5);
		ts.add(35);
		ts.add(55);
		ts.add(95);
		ts.add(65);
		ts.add(60);
		ts.add(45);
		ts.add(40);
		ts.add(75);

		System.out.println(ts);
		
		//returns the next greater element
		System.out.println(ts.higher(75));
		
		//returns the previous smaller number
		System.out.println(ts.lower(45));
		
		//Returns the same value if present, else next greater value
		System.out.println(ts.ceiling(45));
		
		//Returns the same value if present, else previous smaller value
		System.out.println(ts.floor(45));
		
		//returns the lowest value 
		System.out.println(ts.first());
	
		//returns the highest value 
		System.out.println(ts.last());
		
//		int max = Integer.MIN_VALUE;
//		
//		for(int num : ts) {
//			max=num;
//		}
//		System.out.println("Highest value: "+ max);

		for(int integer :ts)
		{
			
			System.out.println("Highest value is"+integer);
		}
	}

}
