package strings;

import java.util.Scanner;

public class SBexample {

	public static void main(String[] args) {
	// write a code to take a sentence and
	// reverse each word only.
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Sentence: ");
		String sentence = sc.nextLine();
		
		
		String words[] = sentence.split(" ");
		for(int i=0;i<words.length;i++)
		{
			StringBuilder sb = new StringBuilder(words[i]);
			sb.reverse();
			System.out.println(sb+" ");
		}
	}

}
