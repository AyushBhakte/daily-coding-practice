package com.list.linkedlist;

import java.util.LinkedList;

public class LinkedList2 {

	public static void main(String[] args) 
	{
		LinkedList <String> list = new LinkedList<>();
		
		list.add("Ayush");
		list.add("Alpesh");
		list.add("Akshay");
		
		//Insertion from head and tail
		list.addFirst("Ayush");
		list.addLast("Anuj");
		
	//	System.out.println(list);
		
//		System.out.println("The First Element of the list"+list.getFirst());
//		System.out.println("The Last Element of the list"+list.getLast());
	
		String removeFirst = list.removeFirst();
		String removeLast = list.removeLast();
		
		System.out.println("The First Element removed is "+list.getFirst());
		System.out.println("The Last Element removed is "+list.getLast());
		System.out.println("Remaining list"+list);
		
	}

}
