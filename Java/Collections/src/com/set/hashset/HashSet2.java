package com.set.hashset;

import java.util.HashSet;
import java.util.Iterator;

public class HashSet2 {

	public static void main(String[] args) 
	{
		
		HashSet<String> set = new HashSet<>();
		set.add("Pav Bhaji");
		set.add("Dahi Vada");
		set.add("Mannchurian");
		set.add("Veg Nooodles");
		set.add("Samosa");
//		System.out.println(set.size());
//
//		for(String str : set)
//		{
//			System.out.println(set);
//		}
//		
		Iterator<String> it = set.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
	}

}
