package arrayExample;

import java.util.Scanner;

public class Mdarray {

	public static void main(String[] args) {
		// 1D Array
		/*
		  Scanner sc = new Scanner(System.in);
		  System.out.println("Enter the Array Elements: "); int arr[]=new int[3];
		  for(int i=0;i<arr.length;i++) { arr[i]=sc.nextInt(); }
		  
		 //printing for(int i=0;i<arr.length;i++) { System.out.println(arr[i]+" "); }
		 */
		
		// 2D Array
		/*
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Elements: ");

//		int arr[]=new int[3][3]; //Jagged Array
		int arr[][] = new int[3][3];

		// taking input
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				arr[i][j] = sc.nextInt();

			}
		}

		// printing output
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	*/
	/* 3D Array
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Elements: ");

//		int arr[]=new int[3][3]; //Jagged Array
		int arr[][][] = new int[3][3][3];

		// taking input
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				for(int k=0;k<3;k++) {
				arr[i][j][k] = sc.nextInt();
				}
			}
		}

		// printing output
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				for(int k=0;k<3;k++) {
				System.out.print(arr[i][j][k] + " ");
				}
				}
			System.out.println();
		}
	*/

		/*
		write a code to take input a 3x3 and find th largest and smallest number amoung it.
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Elements: ");

//		int arr[]=new int[3][3]; //Jagged Array
		int arr[][] = new int[3][3];

		// taking input
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				arr[i][j] = sc.nextInt();

			}
		}
        
		int max=arr[0][0];
		int min=arr[0][0];
		
		// printing output
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if(arr[i][j]>max) {
				max=arr[i][j];	
				}
				if(arr[i][j]<min) {
					min=arr[i][j];
				}
				}
		}
		System.out.println("Largest NUmber= "+max);
		System.out.println("Smallest NUmber= "+min);
	*/
		
	/*
		write a code to take input a 3x3 and find the sum of each cloumn.
		smaple input :
			123
			456
			789
			output:
				123=6
				456=15
				789=24
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Elements: ");
		int arr[][] = new int[3][3];

		// taking input
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				arr[i][j] = sc.nextInt();

			}
		}	
		// printing output
		for (int i = 0; i < 3; i++) {
			int sum = 0;
			for (int j = 0; j < 3; j++) {
				sum+=arr[i][j];		
			}
		System.out.println("Column "+(i+1)+"="+sum);
		}
		
*/
		//mirror matrix
		/*
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Elements: ");
		int arr[][] = new int[3][3];

		// taking input
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
				// printing output
				for (int i = 0; i < 3; i++) {
					for (int j = 2; j >=0; j--) {		
					System.out.print(arr[i][j]+" ");
					}
				System.out.println();
			}
*/
		
		//transpose matrix
		/*
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Elements: ");
		int arr[][] = new int[3][3];

		// taking input
		
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				arr[i][j] = sc.nextInt();
			}
}
		System.out.println("original matrix");
		for (int i = 0; i < 3; i++) {
			for (int j= 0; j < 3; j++) {		
			System.out.print(arr[i][j]+" ");
			}
		System.out.println();
	}

		
		//printing transpose matrix
		System.out.println("transpose matrix");
		for (int i = 0; i < 3; i++) {
			for (int j= 0; j < 3; j++) {		
			System.out.print(arr[j][i]+" ");
			}
		System.out.println();
	}
*/
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Elements: ");
		int arr[][] = new int[3][3];

		// taking input
		
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				arr[i][j] = sc.nextInt();
			}
}
		System.out.println("original matrix");
		for(int i=0;i<3;i++)
		{
		for(int j=0;j<3;j++)
		{
		System.out.print(arr[i][j]+" ");
		}
		System.out.println();
		}
		
		//printing 90 Degree Rotation matrix
		System.out.println("90 Degree Rotation");
		for(int i=0;i<3;i++)
		{
		for(int j=2;j>=0;j--)
		{
		System.out.print(arr[j][i]+" ");
		}
		System.out.println();
		}
	}		
}
