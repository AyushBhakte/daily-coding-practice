package com.synchronizationExamples;

public class ThreadClass {

	public static void main(String[] args) throws InterruptedException {
		
		DeadLockExamples dead = new DeadLockExamples(); 
				
		Runnable r1 = new Runnable()
				{
			public void run()
			{
				dead.display();
			}
				};
		Thread t1 = new Thread(r1);

		Runnable r2 = new Runnable()
				{
			public void run()
			{
				dead.info();
			}
				};
		Thread t2 = new Thread(r2);

		t1.start();
		t1.join();
		t2.start();

	}
}
