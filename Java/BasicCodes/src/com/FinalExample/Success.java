package com.FinalExample;
//since Cyber class is final you cannot inherit it from other classes
public class Success //extends Cyber
{
// this method cannot be overriden because of final

// public void display() {
//	System.out.println("This is display of success");
// }
	public static void main(String[] args) {
		Cyber sc = new Cyber();
//		Cyber sc = new Success();
		sc.display();
	}

}
