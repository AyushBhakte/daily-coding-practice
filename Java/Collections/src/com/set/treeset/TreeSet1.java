package com.set.treeset;

import java.util.Collections;
import java.util.TreeSet;

public class TreeSet1 {

	public static void main(String[] args) 
	{
		
		TreeSet<Integer> ts = new TreeSet<>(Collections.reverseOrder());
		ts.add(55);
		ts.add(12);
		ts.add(45);
		ts.add(70);
		ts.add(50);
		
		System.out.println(ts);
	
		boolean b = ts.add(70);
		
		System.out.println("Duplicate entry check "+b +" "+ts);
		
//		ts.add(null);
//		
//		System.out.println(ts);
//		
		
		
		
	}
}
