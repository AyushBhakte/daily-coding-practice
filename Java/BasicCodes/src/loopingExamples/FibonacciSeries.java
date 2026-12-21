package loopingExamples;

public class FibonacciSeries {

	public static void main(String[] args) {
		int a=0;
		int b=1;
		int c=0;
//		System.out.print(a+" "+b+" ");
		for(int i =1;i<=18;i++) {
			
			c=a+b;
			if(c%2==0) {
				System.out.print(c+" ");
			}
			a=b;
			b=c;
		}
	}

}
