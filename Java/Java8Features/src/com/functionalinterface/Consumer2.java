package com.functionalinterface;
import java.util.function.*;
import java.util.Scanner;
public class Consumer2 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		String userName = sc.nextLine();
		int num = sc.nextInt();
	
		Consumer<Integer> add = (number)->{
			int result = 0;
			for(int i=1; i<=number; i++)
			{
				result +=i;
			}
			System.out.println(result);
			};
			add.accept(num);
	}
}
