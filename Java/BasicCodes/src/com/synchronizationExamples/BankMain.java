package com.synchronizationExamples;

public class BankMain {

	public static void main(String[] args) {
	ATM atm = new ATM();
	Runnable r1= new Runnable() {
		public void run() {
			for(int i=1;i<=5;i++) {
			atm.deposit(500);
			}
		}
	};
	Thread t1 =  new Thread(r1);
	
	Runnable r2= new Runnable() {
		public void run() {
			for(int i=1;i<=5;i++) {
			try {
				atm.withdraw(600);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			};
			}
		}
	};
	Thread t2 =  new Thread(r2);
	
	t1.start();
	t2.start();

}
}