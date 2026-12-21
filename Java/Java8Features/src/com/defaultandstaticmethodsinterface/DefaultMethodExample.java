package com.defaultandstaticmethodsinterface;

public class DefaultMethodExample {

	public static void main(String[] args) {
		
		Car c = new Car();
		c.start();
		Vehicle.accelarate();
		c.horn();
		
		Bike b = new Bike();
		b.start();
		Vehicle.accelarate();
		b.horn();
		
		
	}

}
