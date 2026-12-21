package ArrayLilst;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class SecondLargestNumber {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
		al.add(50);
		al.add(30);
		al.add(10);
		al.add(90);
		al.add(75);
		
		int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
		        for (int num : al) {
		            if (num > largest) {
		                secondLargest = largest;
		                largest = num;
		            } else if (num > secondLargest && num != largest) {
		                secondLargest = num;
		            }
		        }

		        System.out.println("Second Largest Number = " + secondLargest);
		    }
		

	}