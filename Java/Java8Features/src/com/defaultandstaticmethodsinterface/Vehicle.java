package com.defaultandstaticmethodsinterface;

public interface Vehicle 
{
	void start();
	default void horn() {
		System.out.println("Beep Beep!");
	}
	
	static void accelarate()
	{
		System.out.println("Giving Acceleration to move forward");
	}
	
	
}
