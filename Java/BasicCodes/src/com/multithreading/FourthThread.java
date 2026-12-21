package com.multithreading;

public class FourthThread extends Thread {

	public void run() {
		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getPriority());
	}
	public static void main(String[] args) {
		FourthThread t1 = new FourthThread();
		t1.setName("Don");
		t1.setPriority(9);
		FourthThread t2 = new FourthThread();
		t2.setName("Gabbar");
		t2.setPriority(2);
		FourthThread t3 = new FourthThread();
		t1.setName("Mugambo");
		
		t1.start();
		t2.start();
		t3.start();
	}

}
