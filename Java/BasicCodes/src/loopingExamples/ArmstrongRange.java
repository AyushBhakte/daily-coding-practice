package loopingExamples;

public class ArmstrongRange {

	public static void main(String[] args) {
		
		for(int j=1;j<=10000;j++)
		{
		int num = j;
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
			System.out.println(sum);
		}
		}

}
}
