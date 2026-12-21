package com.list.linkedlist;

import java.util.LinkedList;

public class LinkedList3 {

	public static void main(String[] args) 
	{
//		LinkedList<String> queue = new LinkedList<>();
//		queue.addLast("Apple"); //
//		queue.addLast("WaterMelon");
//		queue.addLast("Banana");
//		queue.addLast("Strawberry");
//		queue.addLast("Cherry");
//		
//		System.out.println(queue);
//		
//		System.out.println("Removed First Element from list "
//		+queue.removeFirst()); //dequeue
//		 System.out.println(queue);

			LinkedList<String> stack = new LinkedList<>();
			stack.push("Shrikhand Puri");//for data insertion 
			stack.push("Puran Poli");
			stack.push("Gulab jamun");
			stack.push("Varan Bhaat");
			stack.push("Papad");
			stack.push("Amti");
			stack.push("Loncha");
			stack.push("Salad");
	
			System.out.println(stack);
			
			// removing elements using pop.
			System.out.println("Poping one element" +stack.pop());
			
			System.out.println(stack);
	
			System.out.println("Poping one element" +stack.pop());
			
			System.out.println(stack);
	
	}

}
