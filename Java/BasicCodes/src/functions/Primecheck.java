package functions;
import java.util.Scanner;
public class Primecheck {

	public static void main(String[] args) {
	System.out.println("Enter a number: ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		boolean result = primecheck(num);
	    System.out.println(result);
	}
	public static boolean primecheck(int num) {
		if(num<=1)
		{
			return false;
		}
		for(int i=2;i<=Math.sqrt(num);i++)
		{
			if(num%i==0) {
				return false;
			}	
		}
		return true;
	}
}
