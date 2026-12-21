package loopingExamples;

public class AlternateNumberpattern {

	public static void main(String[] args) {

		int num=2;
		for(int i =1;i<=8;i++)
		{
			System.out.println(num+" ");
//			if(i%2!=0)
//			{
//				num=num+3;
//							}
//			else {
//				num=num+2;
//			}
			if(i%2==0)
				{
					num=num+2;
								}
				else {
					num=num+3;
				}

		
		
		}
	}

}
