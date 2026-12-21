package com.synchronizationExamples;

public class SyncExample1 {
//display behaves as a resource
	public static synchronized void display(int a ,int b)
	{
		for(int i=a;i<=b;i++)
		{
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(i);
		}
	}
	public static void main(String[] args) {
		
		SyncExample1 sync = new SyncExample1(); 
		
		Runnable r1 = new Runnable() {
			public void run()
			{
				display(1, 5);
			}
		};
		Thread t1 = new Thread(r1);
		
		Runnable r2 = new Runnable() {
			public void run()
			{
				display(101, 105);
			}
		};
		Thread t2 = new Thread(r2);		
		
		Runnable r3 = new Runnable() {
			public void run()
			{
				display(11, 15);
			}
		};
		Thread t3 = new Thread(r3);
	
	t1.start();
	t2.start();
	t3.start();
	
	}
	
}
