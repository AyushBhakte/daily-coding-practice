package loopingExamples;
import java.util.Scanner;
public class ExtractionofNo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number: ");
		int num=sc.nextInt();
		//sum of digits
		//int sum=0;

		//		while(num>0)
//		{
//			int rem=num%10;
//			sum=sum+rem;
//			num=num/10;
//		}
//products of digit	
//		int sum=1;
//
//			while(num>0)
//		{
//			int rem=num%10;
//			sum=sum*rem;
//			num=num/10;
//		}
//		
//		
//		System.out.println(sum);
		
//		spy number
		int sum=1;
		int prod=0;
		while(num>0) {
			int rem=num%10;
			sum=sum*rem;
			prod=prod+rem;
			num=num/10;
		}
		sum=prod;
		System.out.println("spynumber");
	}

}
