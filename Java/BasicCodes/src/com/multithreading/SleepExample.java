package com.multithreading;

public class SleepExample extends Thread{

	public void run()
	{
	//	System.out.println(Thread.currentThread().getName());
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print("* ");
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		
		SleepExample t1 = new SleepExample();
		SleepExample t2 = new SleepExample();
		SleepExample t3 = new SleepExample();
		
		t1.setName("Pehla");
		t2.setName("Dusra");
		t3.setName("Tisra");
	
		t1.start();
//		t2.start();
//		t3.start();
	}

}
