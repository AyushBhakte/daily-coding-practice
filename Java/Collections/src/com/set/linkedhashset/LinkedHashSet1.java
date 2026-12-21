package com.set.linkedhashset;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class LinkedHashSet1 {

	public static void main(String[] args) 
	{
		
//		HashSet<Integer> lhs = new HashSet<>(); 
		// it doesn't maintain insertion order
		
		LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
		//it maintain insertion order
		lhs.add(50);
		lhs.add(20);
		lhs.add(30);
		lhs.add(10);
		lhs.add(null);
		lhs.add(null);
		
		
		System.out.println(lhs);
		//Collections.sort(lhs);
		//it doesn't use collecxtion.sort because collection 
		//maintain indexses and linekedhashset will not support for set 
		
		//Collections.shuffle(lhs); 
		//will not support for set
		
		
	
	
	
	}

}
