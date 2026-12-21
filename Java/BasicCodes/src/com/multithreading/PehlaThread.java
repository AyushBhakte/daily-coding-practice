package com.multithreading;

public class PehlaThread extends Thread {

	public void run() // Running
	{
		System.out.println(Thread.currentThread().getName());
	}//Termination
	public static void main(String[] args) 
	{
		PehlaThread t1 = new PehlaThread();//new
		PehlaThread t2 = new PehlaThread();
		PehlaThread t3 = new PehlaThread();
		 t1.start();//runnable
		 t2.start();//runnable
		 t3.start();//runnable
	
	}

}
