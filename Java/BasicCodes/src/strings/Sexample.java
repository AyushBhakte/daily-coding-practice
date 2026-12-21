package strings;
import java.util.Scanner;
public class Sexample {

	public static void main(String[] args) {
	/*	String s = "Application";
		System.out.println(s.charAt(5));
		System.out.println(s.length());
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
	
	System.out.println(s.substring(5));
	
	//substring
	String billi = s.substring(5,8);
	System.out.println(billi);
	*/
	
		String s = "engineering";
		//indexof
		//System.out.println(s.indexOf('a'));
		System.out.println(s.lastIndexOf('n',7));
		System.out.println(s.indexOf('n',2));
		
		
		
	/*write a code to take a word as an input
	and covert it into its relevant piglatin form.
	
	System.out.println("Enter a Word: ");
	Scanner sc= new Scanner(System.in);
	String word = sc.nextLine();
	word=word.toUpperCase();
	String s1="";
	String s2="";
	
	for(int i=0;i<word.length();i++)
	{
		char ch = word.charAt(i);
		if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
		{
			s1=word.substring(i);
			break;
		}
		else {
			s2 = s2+ch;
		}
	}
	System.out.print(s1+s2+"AY");
	*/
	}

}
