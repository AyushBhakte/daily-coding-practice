package com.map.treemap;

import java.util.TreeMap;

public class TreeMap2 {

	public static void main(String[] args) {
		TreeMap<Integer,String>prods = new TreeMap<>();
		prods.put(104, "Electronics");
		prods.put(101, "Cosmetics");
		prods.put(106, "Home Appliances");
		prods.put(103, "Clothing");
		prods.put(102, "Groceries");

//		System.out.println(prods.firstEntry());
		
//		System.out.println(prods.lastEntry());
		
//		System.out.println(prods.ceilingEntry(105));
		
//		System.out.println(prods.floorEntry(105));
		
		System.out.println(prods);
	}
}
