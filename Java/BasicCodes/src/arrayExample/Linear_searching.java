package arrayExample;

import java.util.Scanner;

public class Linear_searching {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int arr[] = new int[10];
		System.out.println("Enter Array Elements: ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();

		}
		System.out.println("Enter the Target value: ");
		int target = sc.nextInt();
		int ind = 0;
		boolean check = false;
		// logic for linear search
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == target) {
				ind = i;
				check = true;
				break;
			}
		}
		if (check) {
			System.out.println("Target found in ");
			System.out.println("Index: " + ind);
			System.out.println("Position: " + (ind + 1));
		} else {
			System.out.println("Target Not found!");
		}
	}

}
