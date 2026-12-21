package pattern;

public class jumblewords {

	public static void main(String[] args) {
		for(int i=1;i<=20;i++)
		{
			for(int j=1;j<=20;j++)
			{
				double r=(Math.random()*26)+65;
				int a = (int)r;
				System.out.print((char)a+" ");
			}
			System.out.println();
		}

	}

}
