package com.NestedClassExample;

public class Biryani {
	static String type = "Hyderabadi";
	static class Ingredients
	{
		public static void cook()
		{
			System.out.println("Biryani Order Accepted!");
			System.out.println("Your choice:"+type);
			System.out.println("Enjoy your meal");
		}
	}
}
