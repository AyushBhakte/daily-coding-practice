package com.polymorphismExample;

public class Betaji extends Pitaji {
	public Betaji(String name)// constructor chaining

	{
		super("Sunil");
		System.out.println("MAIN HUN BEATAJI - " + name);
	}

	public void display(String city)// Method Overriding
	{
		super.display("Gangtok");
		System.out.println("I AM BETAJI residing in " + city);
	}
}
