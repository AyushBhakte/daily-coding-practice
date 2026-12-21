package ArrayLilst;

import java.util.ArrayList;

public class MoveAllZeros {

	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<>();
		
		list.add(0);
		list.add(1);
		list.add(0);
		list.add(1);
		list.add(1);
		
		int count = 0;
		
		for(int i=0;i<list.size();i++)
		{
			if(list.get(i)==0)
			{
				list.remove(i);
				count++;
				i--;
			}
		}
		
		for(int i=0;i<count;i++) {
			list.add(0);
			
		}
		System.out.println(list);
	}

}
