package com.multithreading;

public class CarShowroom {

	public static void mahindra()
	{
		System.out.println("Mahindra Best Car - Thar");
	}
	public static void tata()
	{
		System.out.println("Tata Best Car - Nexon");
	}
	public static void hyundai()
	{
		System.out.println("Hyundai Best Car - Creata");
	}
	
	public static void main(String[] args) 
	{
	Runnable r1 = new Runnable()
			{
		public void run()
		{
			mahindra();
		}
			};
			Thread t1 = new Thread(r1);
		
	Runnable r2 = new Runnable()
			{
		public void run()
		{
			tata();
		}
			};
			Thread t2 = new Thread(r2);
			
	Runnable r3 = new Runnable()
			{
		public void run()
		{
			hyundai();
		}
			};
			Thread t3 = new Thread(r3);
			t1.start();
			t2.start();
			t3.start();
	
	}

}
