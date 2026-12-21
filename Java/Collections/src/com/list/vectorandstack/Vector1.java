package com.list.vectorandstack;

import java.util.Enumeration;
import java.util.Vector;
public class Vector1 {

	public static void main(String[] args) 
	{
		
		Vector<String> days = new Vector<>();
		days.add("monday");
		days.add("tuesday");
		days.add("wednesday");
		days.add("thrusday");
		days.add("friday");
		days.add("saturday");
		days.add("sunday");
		days.add("children day");
		days.add("father day");
		days.add("independence day");
		days.add("choclate day");
	
		System.out.println(days);
		System.out.println("The size of vector = "+days.size());
		System.out.println("Type default memory slot allocated = "
		+days.capacity());
		
		Enumeration<String> a = days.elements();
		System.out.println("--------------------");
		while(a.hasMoreElements())
		{
			System.out.println(a.nextElement());
		}
		
	}

}
