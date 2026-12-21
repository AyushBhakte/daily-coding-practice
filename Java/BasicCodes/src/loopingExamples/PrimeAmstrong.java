package loopingExamples;
import java.util.Scanner;
public class PrimeAmstrong {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:  ");
		int num = sc.nextInt();
		int count = 0;
		int copy = num;
		int sum=0;
		while (num > 0) {
			int rem = num % 10;
//			sum = sum + ( rem*rem*rem);
			sum = sum+(int)Math.pow(rem,count);
			num = num / 10;
		}
		for(int i=1;i<=copy;i++)
		{
			if(copy%i==0) {
				count++;
			}
			
		}
		if(sum==copy && count==2) {
			System.out.println("Number is Prime and special");
		}
		else
		{
			System.out.println("Number is prime not special");
		}

	
	}

}
