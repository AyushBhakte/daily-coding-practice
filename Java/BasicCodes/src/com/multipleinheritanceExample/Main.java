package com.multipleinheritanceExample;

public class Main {

	public static void main(String[] args) {
		Bird b = new Bird();
		
		b.breathe();//from LivingThing
		b.eat();//from Animal
		b.fly();//from Bird
	}

}
