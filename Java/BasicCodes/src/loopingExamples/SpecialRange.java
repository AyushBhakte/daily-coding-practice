package loopingExamples;

public class SpecialRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int j=1;j<=10000;j++)
		{
		int num=j;
		int copy = num;
		int sum = 0;
		while (num > 0) {
			int rem = num % 10;
			int fact=1;
			for(int i=1;i<=rem;i++) {
				fact=fact*i;
			}
			sum = sum + fact;
			num = num / 10;
		}
		if (sum == copy) {
			System.out.println(sum);
		}
		}
	}

}
