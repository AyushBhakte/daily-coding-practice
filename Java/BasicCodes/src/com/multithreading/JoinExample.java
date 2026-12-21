package com.multithreading;

public class JoinExample extends Thread {
	
	public void run()
	{
		System.out.println(Thread.currentThread().getName());
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		JoinExample t1 = new JoinExample();
		JoinExample t2 = new JoinExample();
		JoinExample t3 = new JoinExample();
		
		t1.setName("Apple");
		t2.setName("Bada Apple");
		t3.setName("Chota Apple");
		
		
		t1.start();
		t1.join();
		t2.start();
		t2.join();
		t3.start();
		
	}

}
