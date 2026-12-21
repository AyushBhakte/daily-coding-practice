package arrayExample;

public class Example2 {

	public static void main(String[] args) {
	// TODO Auto-generated method stub
		int arr[] = { 11, 22, 33, 44, 55, 66, 77 };
		//using for each loop

		int sum=0;
		for(int n:arr)
{
			sum+=n;

}
		System.out.println(sum);
	}

}
