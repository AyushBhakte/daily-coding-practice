package com.synchronizationExamples;

public class SyncExample2 {

	static String tala = "tala-chabhi";
	public synchronized static void display(int a ,int b) {
		System.out.println("Thread aagaye oyee!");
		System.out.println("Before Starting");
		
		try {
			synchronized(tala){
				for(int i=a;i<=b;i++)
				{
					System.out.println(i);
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("After finishing");
		System.out.println("Sampla Vishay!");
	}
	public static void main(String[] args) {
	
		Runnable r1 = new Runnable() {
			public void run()
			{
				display(5,10);
			}
		};
		Thread t1 = new Thread(r1);
	
		Runnable r2 = new Runnable() {
			public void run()
			{
				display(105,110);
			}
		};
		Thread t2 = new Thread(r2);
	
		Runnable r3 = new Runnable() {
			public void run()
			{
				display(11,15);
			}
		};
		Thread t3 = new Thread(r3);

		t1.start();
		t2.start();
		t3.start();
	
	}
}
