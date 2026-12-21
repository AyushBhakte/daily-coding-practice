package functions;
import java.util.Scanner;
public class SalaryExample {

	public static void main(String[] args) {
		System.out.println("Enter a base salary: ");
		Scanner sc = new Scanner(System.in);
		double basesalary = sc.nextDouble();
		
		double result = salarycalculator(basesalary);
		System.out.println("Final salry:"+result);

	}
	public static double salarycalculator (double basesalary) {
		double pf=0.12*basesalary;
		double tax=0.10*basesalary;
		
		double finalsalary = basesalary-pf-tax;
		return finalsalary;
	}
}
