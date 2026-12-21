package strings;

import java.util.Scanner;

public class StingEx {

	public static void main(String[] args) {
		System.out.println("Enter a sentence: ");
		Scanner sc = new Scanner(System.in);
		String sentence=sc.nextLine();
		
		
		int vowels=0,consonent=0,spaces=0,words=0;
		for(int i=0;i<sentence.length();i++)
		{
			char ch=sentence.charAt(i);
			
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
				{
					vowels++;
				}
				else if(ch==' ') {
				spaces++;
				}
				
				else {
					consonent++;
				}
			}
		
	
	System.out.println("Word = "+words);
	System.out.println("Vowels = "+vowels);
	System.out.println("Consonents = "+consonent);
	System.out.println("Spaces = "+spaces+1);
	
	
	}

}
