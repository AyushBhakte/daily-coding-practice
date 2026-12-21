package com.map.linkedhashmap;

import java.util.LinkedHashMap;

public class LinkedHashMap1 {

	public static void main(String[] args) 
	{
		LinkedHashMap<String,String> lhm = new LinkedHashMap<>();
		lhm.put("Key 1", "React");
		lhm.put("Key 3", "HTML");
		lhm.put("Key 5", "Css");
		lhm.put("Key 4", "Bootstrap");
	
		System.out.println(lhm);
		
		LinkedHashMap<String,String> cache = new LinkedHashMap<>(5, 0.75f, true);
		cache.put("Key 1", "React");
		cache.put("Key 3", "HTML");
		cache.put("Key 5", "Css");
		cache.put("Key 4", "Bootstrap");
		
		cache.get("Key 1");
		cache.get("Key 3");
		System.out.println(cache);
	}

}
