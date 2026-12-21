package loopingExamples;

import java.util.Scanner;

public class EmirpNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int num = sc.nextInt();
		int count = 0;
		for(int i=1;i<=num;i++)
			{
				if(num%i==0)
					{
						count++;
					}
			}
		if(count == 2)
			{
				int rev=0;
				while(num>0)
					{
						int rem = num%10;
						rev = rev*10+rem;
						num = num/10;
					}
				
				int count2 = 0;
				for(int i=1;i<=rev;i++)
					{
						if(rev%i==0)
							{
								count2++;
							}
					}
				if(count2 == 2)
					{
						System.out.println("Emirp No");
					}
				else
					{
						System.out.println("Not Emirp Number");
					}
			}
		else
			{
				System.out.println("Not Prime,Hence not emirp");
			}
	
	}

}
