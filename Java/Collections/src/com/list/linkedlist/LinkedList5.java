package com.list.linkedlist;

import java.util.Collections;
import java.util.LinkedList;

public class LinkedList5 {

	public static void main(String[] args) 
	{
		
		LinkedList<Integer> list = new LinkedList<>();
		list.add(75);
		list.add(22);
		list.add(45);
		list.add(50);
		list.add(99);
		list.add(75);
		list.add(75);
		
		System.out.println(list);
		
		Collections.sort(list);
		System.out.println("Sorted List "+list);
		
		Collections.sort(list,Collections.reverseOrder());
		System.out.println("Descending order "+list);
		
		Collections.swap(list, 1, 2);
		System.out.println("Swapping Numbers "+list);
		
		Collections.reverse(list);
		System.out.println("reversed list"+list);
		
		Collections.shuffle(list);
		System.out.println("Shuffled list "+list);
	}

}
