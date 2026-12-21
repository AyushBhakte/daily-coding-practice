package com.FinalExample;

public class Cyber {
	final String course = "Core Java ";

	final public void display() {
		// course = "Python"; this is not posssible because of final
		System.out.println("You are here to learn " + course);
	}
}
