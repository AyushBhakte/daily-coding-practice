package com.abstractionExaample;

public class SBI extends RBI{

	public void office(String head,String governor) {
		System.out.println("Head office : "+head);
		System.out.println("Governor : "+governor);
		
	}
	public static void main(String[] args) {
		RBI sbi = new SBI();
		sbi.display();
		RBI.bestBankofRBI("State bank of india(SBI)");
		sbi.office("Mumbai","Sanjay Malhotra");
	}

}
