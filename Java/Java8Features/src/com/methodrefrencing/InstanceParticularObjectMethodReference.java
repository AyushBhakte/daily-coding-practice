package com.methodrefrencing;

import java.util.function.Consumer;

class Printer{
	
	public void printFromattedMsg(String msg) {
		System.out.println
		("****<< JOB IS :- " +msg+ " AND HAVING THE HIGHER PAYROLL>>****");
	}
}

public class InstanceParticularObjectMethodReference {

	public static void main(String[] args) {
	
		Printer print = new Printer();

//		Consumer<String> logger = (msg) -> print.printFromattedMsg(msg); 
//		logger.accept("Full Stack Developer");
	
		Consumer<String> logger = print::printFromattedMsg;

		logger.accept("Developer");
	}


}
