package com.list.arraylist;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class ArrayList4 {

	public static void main(String[] args) 
	{
		
	ArrayList<Integer> al = new ArrayList<>();
	al.add(50);
	al.add(30);
	al.add(10);
	al.add(90);
	al.add(75);
	
	System.out.println(al);
	
	Collections.sort(al);
	System.out.println("After sorting in Ascending order "+al);
	
	Collections.sort(al,Collections.reverseOrder());
	System.out.println("After sorting in descending order "+al);
		
	}

}
