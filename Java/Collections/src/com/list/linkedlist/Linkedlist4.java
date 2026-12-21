package com.list.linkedlist;

import java.util.LinkedList;

public class Linkedlist4 {

	public static void main(String[] args) 
	{
		LinkedList<Product> plist = new LinkedList<>();
		plist.add(new Product(1,"I Phone 17 pro",125000,"Apple"));
		plist.add(new Product(2,"Watch",40000,"Titan"));
		plist.add(new Product(3,"Sunglasses",20000,"Gucci"));
		plist.add(new Product(4,"Sneaker",5000,"Puma"));
		
		double totalAmount = 0.00;
		
		for(Product p :plist)
		{
			System.out.println(p.getpName()+" "+p.getPrice());
			totalAmount += p.getPrice();
			
		}
		
		System.out.println("Your Total Bill is :- " + totalAmount);
		System.out.println("Thank you Visit Again!!!");
		
		
		
		
	}

}
