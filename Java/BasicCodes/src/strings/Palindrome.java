package strings;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a word: ");
		String word = sc.nextLine();
		String rev = sc.nextLine();
		for(int i=word.length()-1;i>=0;i--)
		{
			rev= rev+word.charAt(i);
		}
		if(word.equalsIgnoreCase(rev))
		{
			System.out.println(word+" = is palindrome word");
		}
		else
		{
			System.out.println(word+" = is not palindrome word");
		}
	}

}
