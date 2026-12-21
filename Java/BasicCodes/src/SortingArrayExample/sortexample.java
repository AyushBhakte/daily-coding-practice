package SortingArrayExample;
import java.util.Arrays;
import java.util.Scanner;
public class sortexample {

	public static void main(String[] args) {
	//	Scanner sc = new Scanner(System.in);

//write a code to find the second largest number in an given unsorted array
	/*	
		int arr[] = new int[5];

        System.out.println("Enter array elements:");
        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Bubble Sort 
        for(int i = arr.length - 2; i >= 0; i--) {
            for(int j = 0; j <= i; j++) {

                if(arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        // Find second largest
        int largest = arr[arr.length - 1];
        int second = arr[arr.length - 2];

        // Handle duplicates (important)
        for(int i = arr.length - 2; i >= 0; i--) {
            if(arr[i] != largest) {
                second = arr[i];
                break;
            }
        }

        System.out.println("Second Largest: " + second);
    }
}
*/
		
//write a code to take a amount as an input and print its available denomination.
		//available denomination ={500,200,100,50,20,10,5,2,1}
		/*Scanner sc = new Scanner(System.in);
		System.out.println("Enter Amount: ");
		int amount=sc.nextInt();
		int deno[]= {500,200,100,50,20,10,5,2,1};
		for(int i=0;i<deno.length;i++)
		{
			if(deno[i]<=amount) {
			int notes=amount/deno[i];
			System.out.println(deno[i]+"X"+notes+"="+(deno[i]*notes));
			amount =amount-(deno[i]*notes);
			}
		}
	}
}
*/
		
		
// write a code to find the missing elements from an array.
// input={1,2,4,6,7,8,9,11}
//output={3,5,10}

//		int arr[]= {1,2,4,6,7,8,9,11};
	//	for(int i=0;i<arr.length-1;i++)
		{
		/*	int current = arr[i];
			int next = arr[i+1];
			
			for(int j=current+1;j<next;j++)
			{
				System.out.print(j+" ");
			}
		*/
		/*	if(arr[i+1]-arr[i]!=1)
			{
				System.out.print((arr[i]+1)+" ");
			}
		}
	}
}
*/
			
			
/*
write a code to take an array with 5 elments 
and rotate it with k times.

sample input = [11,22,33,44,55]
k=2
sample output=[44,55,11,22,33]
*/
		/*	
		    int arr[] = {11, 22, 33, 44, 55};
	        int k = 2;
	        int n = arr.length;

	        // Repeat k times
	        for (int i = 0; i < k; i++) {

	            int last = arr[n - 1]; // store last element

	            // shift elements to right
	            for (int j = n - 1; j > 0; j--) {
	                arr[j] = arr[j - 1];
	            }

	            arr[0] = last; // put last at front
	        }

	        // print result
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	    }
	}
}*/

/*			
			write a code to roate an array anticlockwise
			for k times

			sample input = [11,22,33,44,55,66,77,88,99]
			k=3
			sample output=[44,55,66,77,88,99,,11,22,33]
*/	
			
/*			write a code to merge two Arrays.
			input:
				arr1=[11,22,33]
				arr2=[44,55,66]
				output:[11,22,33,44,55,66]
*/						
			int arr1[] = {11,22,33};
			int arr2[] = {44,55,66};	
			
			int merge[]=new int [arr1.length+arr2.length];
			for(int i=0;i<arr1.length;i++)
			{
				merge[i] = arr1[i]; 
			}
			for(int i=0;i<arr2.length;i++)
			{
				merge[arr1.length+i] = arr2[i]; 
			}
			for(int n:merge)
			{
				System.out.println(n+" ");
			}
			
		}
	}
}
