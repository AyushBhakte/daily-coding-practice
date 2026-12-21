package com.functionalinterface;
import java.util.Scanner;
import java.util.function.*;

public class ConsumerExample {
	public static void main(String[] args) {
		
		Consumer<String> msg = 
				(user)-> System.out.println
				("Welcomme " +user+ " To Functional Interface Session");
				
				Scanner sc = new Scanner(System.in);
				System.out.println("User Ka Naam Dalo");
				String userName = sc.nextLine();
				msg.accept(userName);
				
	}

}

//Take a Number from user and print the sum of Number.