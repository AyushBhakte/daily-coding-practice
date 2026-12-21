package ArrayLilst;

import java.util.ArrayList;
import java.util.HashSet;

public class RemoveDuplicateValue {

	public static void main(String[] args) {
		ArrayList<Integer> al =new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(10);
		al.add(20);
		al.add(30);
		
		 for (int i = 0; i < al.size(); i++) {

	            for (int j = i + 1; j < al.size(); j++) {

	                if (al.get(i).equals(al.get(j))) {
	                    al.remove(j);
	                    j--;
	                }
	            }
	        }

	        System.out.println(al);
	    }
	}		
		
		

