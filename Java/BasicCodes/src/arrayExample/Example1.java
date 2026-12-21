package arrayExample;

public class Example1 {

	public static void main(String[] args) {
		// static declaration

		int arr[] = { 11, 22, 33, 44, 55, 66, 77 };
		System.out.println(arr[4]);
	
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		System.out.println(arr.length);
	}

}
