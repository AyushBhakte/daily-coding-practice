package loopingExamples;

public class PalindromeRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int j=10;j<=10000;j++)
		{
		int num = j;
		int copy = num;
		int sum = 0;
		while (num > 0) {
			int rem = num % 10;
			sum = sum * 10 + rem;
			num = num / 10;
		}
		if (sum == copy) {
			System.out.println(copy+" ");
		}
		}
		}

}
