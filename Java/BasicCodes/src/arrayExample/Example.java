package arrayExample;

import java.util.Scanner;

public class Example {

	public static void main(String[] args) {
	/*
		// write a code to take 10 number as an input in array
		//and only prit even number form it
			Scanner sc=new Scanner(System.in);
			int arr[]=new int[10];
			
			System.out.println("Enter elements for array: ");
			for(int i=0;i<arr.length;i++)
			{
				arr[i]=sc.nextInt();
			}
		
			//finding the even number
			System.out.println("Even Number are:");
			for(int i=0;i<arr.length;i++)
			{
				if(arr[i]%2==0)
				{
				System.out.println(arr[i]);
				}
				}
	*/
			
		//write a code to take 10 number as an input and find
		//the maximum and minimum value in the array
	
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[10];
		
		System.out.println("Enter elements for array: ");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		/*
		//finding the maximum and minimum number
			int max=arr[0];
			int min=arr[0];
		
			for(int i=1;i<arr.length;i++)
			{
				if(arr[i]>max)
				{
					max=arr[i];
				}
				if(arr[i]<min)
				{
					min=arr[i];
				}
			System.out.println("maximum= "+max);
			System.out.println("minimum="+min);
			}
		*/
	
		
		
	}
	}


