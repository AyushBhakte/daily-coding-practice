package com.multithreading;

public class FifthThread implements Runnable {
	public void run() {
		System.out.println(Thread.currentThread().getName());
	}
	public static void main(String[] args) {
		Runnable r1 = new FifthThread();
		Thread t1 = new Thread(r1,"Munjya");
	
		Runnable r2 = new FifthThread();
		Thread t2 = new Thread(r1,"Stree");
	
		Runnable r3 = new FifthThread();
		Thread t3 = new Thread(r1,"Sar Kata");
		
		t1.start();
		t2.start();
		t3.start();
	
	}

}
