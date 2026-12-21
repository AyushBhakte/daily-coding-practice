package functions;

public class Addition {

	public void add(int a,int b)//int a & int b is an parameter.
	{
		System.out.println( a + b);
	}
	
	public static void main(String[] args) {
		Addition a = new Addition();
		a.add(33,44);//33,44, is an arguments.
	}

}
