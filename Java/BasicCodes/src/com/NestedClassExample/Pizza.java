package com.NestedClassExample;
//Example of member Inner class
public class Pizza //outer class
	{
		private String type = "Cheese Burst";
		static String size = "Medium";
		
		class Farmhouse //Inner class
		{
			public void bake()
			{
				System.out.println("Order Recieved");
				System.out.println("FarmHouse Pizza with "+type);
				System.out.println("Pizza Size: "+size);
			
			
			}
		}
	}
