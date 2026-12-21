package com.synchronizationExamples;

public class DeadLockExamples 
{
	String apple = "APPLE";
	String banana = "BANANA";
	
	public void display()
	{
		synchronized(apple)
		{
			System.out.println("I AM APPLE OF DISPLAY!");
			synchronized(banana)
			{
				System.out.println("I AM BANANA OF DISPLAY!");
			}
		}
	}
	public void info()
	{
		synchronized(banana)
		{
			System.out.println("I AM BANANA OF INFO!");
			synchronized(apple)
			{
				System.out.println("I AM APPLE OF INFO!");
			}
		}
	}
}
