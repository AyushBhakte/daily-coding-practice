package loopingExamples;
import java.util.Scanner;
public class SunnyNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		
		int num=n+1;
		double sqrt = Math.sqrt(num);
		if(sqrt == (int)sqrt)
		{
			System.out.println("Its Sunny Number");
		}
		else 
		{
			System.out.println("Not Sunny Number");
		}
	}

}
