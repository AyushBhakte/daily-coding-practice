package com.list.arraylist;

import java.util.ArrayList;

public class ArrayList1 {

	public static void main(String[] args) 
	{
		
		ArrayList<Integer>al1 = new ArrayList<>();
		al1.add(101);
		al1.add(202);
		al1.add(303);
		al1.add(404);
		al1.add(505);
		
		System.out.println(al1);
		
		ArrayList al2 = new ArrayList<>();
		al2.add(1001);
		al2.add("Cyber Success");
		al2.add(true);
		al2.add('W');
		
		System.out.println(al2);
		al2.remove(3);
		System.out.println(al2);
		//for removing a value
		
		boolean check = al2.contains(1002);
		System.out.println(check);
		//checking the value is present or not
		
		al2.addAll(al1);
		System.out.println(al2);
		//for adding or merging a values in one Arraylist.
		
		al2.set(1, "Cyber Success Institute");
		System.out.println(al2);
		//for updating the elements value
		
	}

}
