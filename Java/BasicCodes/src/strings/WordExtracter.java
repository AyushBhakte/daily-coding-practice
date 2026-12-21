package strings;

import java.util.Scanner;

public class WordExtracter {

	public static void main(String[] args) {
		
		//Write a code to take a sentence and count the frequency 
		//of "and","an".
		// sample input : An Elephant and an ant are friends.
		//output and = 1
		//an = 2
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Sentence: ");
		String sentence = sc.nextLine();
		
		int len =sentence.length();
		int and=0,an=0,i,j;
				
		for( i=0;i<=len;i=j+1)
		{
			String word=" ";
			for( j=1;j<len && sentence.charAt(j)!=' ';j++)
			{
				word = word+sentence.charAt(j);
						
			}
			if(word.equalsIgnoreCase("and"))
			{
				and++;
			}
			if(word.equalsIgnoreCase("an"))
			{
				an++;
			}
			System.out.println("And = "+and);
			System.out.println("An = "+an);
		}
	
	
	}

}
