package com.multithreading;

public class Task extends Thread{

	public void run(){
		
	}
	
	
	public static void main(String[] args) {
		
		Task t1 = new Task();
		Task t2 = new Task();
		Task t3 = new Task();
		t1.setName("Pehla");
		t2.setName("Dusra");
		t3.setName("Tisra");
	
		t1.start();
		t2.start();
		t3.start();
	}


}
