package loopingExamples;
import java.util.Scanner;
public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int num = sc.nextInt();
		int copy = num;
		int sum = 0;
		int count=0;
		int num2=num;
		//for Count
		while (num2 > 0) {
			int rem = num2 % 10;
			count++;
			num2 = num2 / 10;
		}
		
		//for armstrong
		while (num > 0) {
			int rem = num % 10;
//			sum = sum + ( rem*rem*rem);
			sum = sum+(int)Math.pow(rem,count);
			num = num / 10;
		}
		if (sum == copy) {
			System.out.println("Armstrong number");
		} else {
			System.out.println("Not Armstrong number");
		}

	}

}		

