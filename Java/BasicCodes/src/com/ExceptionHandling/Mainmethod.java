package com.ExceptionHandling;

public class Mainmethod {

	public static void main(String[] args) {
		System.out.println("Start");
		System.out.println("Welcome");
		//int a=10;
		//String str = "2B2";
		
		
		
		//Exception Handling
		try {
			int arr[]= {11,22,33,44,55};
			int a = arr[2]/0;
			
			
			//String str = null;
			//System.out.println(str.length());
			
			System.out.println("Namaste");
		//int a = Integer.parseInt(str);
		}

		catch(ArrayIndexOutOfBoundsException exp)
		{
			System.out.println("Array Index");
			System.out.println(exp.getMessage());
		}

		
		catch(NullPointerException exp)
		{
			System.out.println("Nullpointer");
			System.out.println(exp.getMessage());
		}		

		catch(RuntimeException exp)
		{
			System.out.println("Runtime");
			System.out.println(exp.getMessage());
		}

		catch(Exception exp)
		{
			System.out.println("Exception");
			System.out.println(exp.getMessage());
		}
					
		System.out.println("Visay Sampla");
		System.out.println("End");
		}

}
