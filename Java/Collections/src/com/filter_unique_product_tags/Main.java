package com.filter_unique_product_tags;

import java.util.HashSet;

public class Main {

	public static void main(String[] args) 
	{
		
		HashSet<Gadget> gadgets = new HashSet<>();
		gadgets.add(new Gadget(101,"Fan",12000.0));
		gadgets.add(new Gadget(102,"AC",35000.0));
		gadgets.add(new Gadget(103,"Refrigerator",45000.0));
	
		//Duplicate Serial Number
		gadgets.add(new Gadget(101,"TV",25000.0));
		gadgets.add(new Gadget(104,"Heater",15000.0));
		
		System.out.println("Final gadgets:");
		
		for(Gadget g:gadgets)
		{
			System.out.println("SerialNumber="+ g.getSerialNumber() +"  ModelName="
					+ g.getModelName() +"  Price="+ g.getPrice());
		}
		
	}
	}
