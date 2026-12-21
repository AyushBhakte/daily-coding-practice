package loopingExamples;

import java.util.Scanner;

public class Primepalindorme {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number:  ");
		int num = sc.nextInt();
		int rev=0;
		int count=0;
		// palindrome number
		while (num > 0) {
			int rem = num % 10;
			rev = rev * 10 + rem;
			num = num / 10;
		}
		//prime
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
			{
				count++;
			}
		}
		if(rev==num && count==2) {
			System.out.println("Number is Prime and Palindrome");
		}
		else {
			System.out.println("Number is not prime nor Palindrome");
		}
	}
}
	
