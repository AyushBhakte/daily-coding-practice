package com.synchronizationExamples;

public class ATM {
	int balance = 700;

	public synchronized void deposit(int amount) {
		balance = balance + amount;
		System.out.println("Deposite successfull : Final Balance : " + balance);
		notifyAll();
	}

	public synchronized void withdraw(int amount) throws InterruptedException {

		if (amount > balance) {
			try {
				throw new ArithmeticException("Insufficient Fund");
			} catch (ArithmeticException e) {
				System.out.println(e.getMessage());
			}
			wait();

		}
		balance = balance - amount;
		System.out.println("Withdraw Sucessfull: Final Balance : " + balance);
	}
}

