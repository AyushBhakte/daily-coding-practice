package com.multithreading;

public class TisraThread {

	public static void main(String[] args) {
		
	Runnable r1 = new Runnable(){
		public void run()
		{
			System.out.println("I am Choota Pandit");
		}
			};
			Thread t1 = new Thread(r1);
			t1.start();
		
			
			Runnable r2 = new Runnable(){
				public void run()
				{
					System.out.println("I am Manjulika");
				}
					};
					Thread t2 = new Thread(r2);
					t2.start();
				
					
					Runnable r3 = new Runnable(){
						public void run()
						{
							System.out.println("I am Tatya Vinchu");
						}
							};
							Thread t3 = new Thread(r3);
							t3.start();
						
			
	}

}
