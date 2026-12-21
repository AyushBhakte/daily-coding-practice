package com.list.linkedlist;

import java.util.LinkedList;

public class Linkedlist {

	public static void main(String[] args) 
	{
		LinkedList<Integer> list = new LinkedList<>();
		list.add(100);
		list.add(200);
		list.add(300);
		list.add(500);
		
		// Inserting element at specific index
		list.add(3,400);
		// update the element value at specific index
		list.set(1, 700);
		
		System.out.println(list);
		
		Integer num = list.get(3);
		System.out.println(num);
	}

}
