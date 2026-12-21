package strings;
import java.util.Scanner;
public class SentenceRevercing {
public static void main(String[]args)
{
	System.out.println("Enter a Senetence: ");
	Scanner sc = new Scanner(System.in);
	String Sentence = sc.nextLine();
	/*
	for(int i=Sentence.length()-1;i>=0;i--)
	{
		System.out.print(Sentence.charAt(i));
	}
*/
	//Reversing of Word but bot sentence order.
	/*String words[]=Sentence.split(" ");
	for(int i=0;i<words.length;i++)
	{
		for(int j=words[i].length()-1;j>=0;j--)
		{
			System.out.print(words[i].charAt(j));
		}
	System.out.print(" ");
	}
	*/
	
	//reversing the sentence but not the words.
	/*String words[] = Sentence.split(" ");
	for(int i=words.length-1;i>=0;i--)
	{
		System.out.print(words[i]+" ");
	}*/
	
	//join method
	/*String str = "entertainment";
	String ch[]=str.split("t");
	String s = String.join(" ", ch);
	System.out.println(s);
	*/
	
	//String to integer and vice versa.
	/*
	String num = "12345";
	int n = Integer.parseInt(num);
	System.out.println(n);
*/
//	int a =89012;
//	String str = String.valueOf(a);
//	System.out.println(str+"sdf");

	int a=4221;
	String s = Integer.toString(a);
	System.out.println(s);
}
}
