package com.defaultandstaticmethodsinterface;

public class Car implements Vehicle{

	@Override
	public void start() {
		System.out.println("Starting the Car ");
	}

	public void horn() {
		System.out.println("Pom Pom");
	}
	
}
