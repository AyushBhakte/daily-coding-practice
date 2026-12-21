package com.multithreading;

public class SixthExample {

	public static void display(int a,int b)
	{
		for(int i=a;i<=b;i++)
		{
			System.out.println(i);
		
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
		}
	}
	public static void main(String[] args) throws InterruptedException {
	
		
		Runnable r1 = new Runnable() {
			public void run()
			{
				display(1,5);
			}
		};
		Thread t1 = new Thread(r1,"SuperMan");
		
		Runnable r2 = new Runnable() {
			public void run()
			{
				display(11,15);
			}
		};
		Thread t2 = new Thread(r2,"BatMan");
		Runnable r3 = new Runnable() {
			public void run()
			{
				display(111,116);
			}
		};
		Thread t3 = new Thread(r3,"IronMan");
		
		t1.start();
		t1.join(3000);
		t2.start();
		t2.join();
		t3.start();
		
	}

}
