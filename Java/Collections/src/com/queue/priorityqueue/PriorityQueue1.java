package com.queue.priorityqueue;

import java.util.PriorityQueue;

public class PriorityQueue1 {

	public static void main(String[] args) 
	{
		PriorityQueue<String>line = new PriorityQueue<>();
//		line.add("Sagar");
//		line.add("Annaya");
//		line.add("Sushant");
//		line.add("Likesh");
//		line.add("Amit");
//		line.add("Zulfikar");
//		line.add("Ritesh");
//		line.add("Zoya");
//		line.add("Rakhi");

		
		line.add("10");
		line.add("60");
		line.add("50");
		line.add("40");
		line.add("30");
		line.add("20");
		
		System.out.println(line);
		System.out.println(" ");
		while(!line.isEmpty())
		{
			System.out.println(line.poll());
		}
	}

}
