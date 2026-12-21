package com.map.treemap;

import java.util.TreeMap;

public class TreeMap1 {

	public static void main(String[] args) {
		TreeMap<Integer,String>prods = new TreeMap<>();
		prods.put(104, "Electronics");
		prods.put(101, "Cosmetics");
		prods.put(106, "Home Appliances");
		prods.put(103, "Clothing");
		prods.put(102, "Groceries");
		
		System.out.println(prods);
		
	//	prods.put(null, "Toys");
		
	//	System.out.println(prods);
		
		prods.put(105, null);
		prods.put(107, null);
		System.out.println(prods);
	}
}
