package arrayExample;

import java.util.Scanner;

public class Bubble_sort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//taking array elements form input
		System.out.println("Enter Array elements: ");
		
		int arr[]=new int[5];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		//bubble sort technique/logic
		for(int i=arr.length-2;i>=0;i--)
		{
			for(int j=0;j<=i;j++)
			{
				if(arr[j]>arr[j+1])
				{
					int temp =arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		
		//printing the sorted array
		for(int i=0;i<arr.length;i++)
		{
		System.out.println(arr[i]+" ");	
		}
	}

}
