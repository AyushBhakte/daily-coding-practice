package ArrayLilst;

import java.util.ArrayList;
import java.util.Collections;

public class PalindromeorNot {

	public static void main(String[] args) {
		ArrayList<Integer> al =new ArrayList<>();
		al.add(1);
		al.add(2);
		al.add(3);
		al.add(2);
		al.add(1);
		
        boolean palindrome = true;

        for (int i = 0; i < al.size() / 2; i++) {

            int first = al.get(i);
            int last = al.get(al.size() - 1 - i);

            if (first != last) {
                palindrome = false;
                break;
            }
        }

        if (palindrome)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}