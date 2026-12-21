package pattern;

public class Example extends rightangle {

	public static void main(String[] args) {

/*(1)	
 		1
		1k
		1k3
		1k3k
		1k3k5
	
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++)
			{
			if(j%2==1)
				{
					System.out.print(j +" ");

				}
				else {
					System.out.print("K ");				
				}
			}
			System.out.println();
		}

*/		

/*(2)		
	5
	44
	333
	2222
	11111
	
	for(int i=5;i>=1;i--)
	{
		for(int j=5;j>=i;j--)
		{
			System.out.print(i+" ");
		}
		System.out.println();
	}
*/	
		
/*(3)	
		5 
		4 4 
		3 3 3 
		2 2 2 2 
		1 1 1 1 1 
		
		for(int i=5;i>=1;i--)
		{
			for(int j=5;j>=i;j--)
			{
				System.out.print(i+" ");
			}
		System.out.println();
		}
*/
/*	
 (4)
5 
5 a 
5 a 3 
5 a 3 a 
5 a 3 a 1 
		for(int i=5;i>=1;i--) {
			for(int j=5;j>=i;j--)
			{
			if(j%2==1)
				{
					System.out.print(j +" ");

				}
				else {
					System.out.print("a ");				
				}
			}
			System.out.println();
		}

	*/	
		
		
/*
 (5)
a
bc
def
ghij
klmno
		

		char ch='a';
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(ch+"");
				//System.out.print(j*3);
				ch++;
			}
			System.out.println();
		}
*/

		
/*
(6)
1 
a b 
2 3 4 
c d e f 
5 6 7 8 9
 
	int num=1;	
	char ch='a';	
	for(int i=1;i<=5;i++)
	{
		for(int j=1;j<=i;j++)
		{
			if(i%2==0) {
				System.out.print(ch+" ");
				ch++;
				
			}
			else {

				System.out.print(num+" ");
				num++;
			}
		}
		System.out.println();
	}
*/		

		
/*
(7) 		
5 
5 a 
5 b 3 
5 c 3 d 
5 e 3 f 1 
		char ch='a';	
		for(int i=5;i>=1;i--)
		{
			for(int j=5;j>=i;j--)
			{
				if(j%2==0) {
					System.out.print(ch+" ");
					 ch++;
					
				}
				else {

					System.out.print(j+" ");
					
				}
			}
			System.out.println();
		}
*/
		
		
/*
(8)		
1
0 1 
1 0 1
0 1 0 1
1 0 1 0 1 


	for (int i=1;i<=5;i++)
	{
		for(int j=1;j<=i;j++)
		{
			System.out.print(j);
	}
	System.out.println();
	}
*/

		
		
/*
(1) 		
*****
****
***
**
*
	for(int i =1;i<=5;i++)
	{
		for(int j=5;j>=i;j--)
		{
			System.out.print("*");
		}
		System.out.println();
	}
*/

/*	
(2) 	
		5 5 5 5 5 
		4 4 4 4 
		3 3 3 
		2 2 
		1	
		for(int i=5;i>=1;i--)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(i+" ");
			}
			System.out.println();
		}
*/
		
		
/*
(3) 
		0 0 0 0 0 
		2 2 2 2 
		4 4 4 
		6 6 
		8
		for(int i=0;i<=8;i=i+2)
		{
			
			for(int j=8;j>=i;j=j-2)
			{
			
				System.out.print(i+" ");
			}
			
			System.out.println();
		}
		*/
		
		
/*
(4)
abcde
fghi
jkl
mn
o
		char ch='a';
		for (int i=5;i>=1;i--)
		{
			for(int j=1;j<=i;j++)
			{
				
				System.out.print(ch+"");
				ch++;
			
			}
			System.out.println();
		}
		 */
	
		
/*
(5)
K2K4K
K2K4
K2K
K2
K
		 
		for (int i=5;i>=1;i--)
		{
			for(int j=1;j<=i;j++)
			{
				if(j%2==1)
				{
					System.out.print("K");
				}
				else {
					
					System.out.print(j +"");
				}
			}
			System.out.println();
		}
*/		

		
/*
(6)		
	char ch;
		for (int i=5;i>=1;i--)
		{
			for(int j=1;j<=i;j++)
			{
				if(i%2==0)
				ch='a';
				else
					ch='A';
				for(int)
			}
			System.out.println();
		}	
*/
		
		
/*
(7)
a 1 b 2 c 
a 1 b 2 
a 1 b 
a 1 
a
		 
		int num;
		char ch;
		for(int i=5;i>=1;i--)
		{
			num=1;
			ch ='a';
			

			for(int j=1;j<=i;j++)
			{
				if(j%2==0)
				{
					System.out.print(num+" ");
					num++;
				}
				else
				{
					
					System.out.print(ch+" ");
					ch++;
				}
			}
			System.out.println();
		}
*/	
		
		
/*
    *
   **
  ***
 ****
*****
		 
		for(int i=1;i<=5;i++)
		{
			for(int k=4;k>=i;k--)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				System.out.print("*");
			}
			System.out.println( );
			}
*/	
		

/*
    *
   **
  ***
 ****
*****
		for(int i=5;i>=1;i--)
		{
			for(int k=1;k<i;k++)
			{
				System.out.print(" ");
			}
			for(int j=5;j>=i;j--)
			{
				System.out.print("*");
			}
			System.out.println( );
			}
*/
		
		
/*		
		*****
		 ****
		  ***
		   **
		    *		
	
		for(int i=1;i<=5;i++)
		{
			for(int k=1;k<i;k++)
			{
				System.out.print(" ");
			}
			for(int j=5;j>=i;j--)
			{
				System.out.print("*");
			}
			System.out.println( );
			}
*/		

/*		
		*****
		 ****
		  ***
		   **
		    *		
		for(int i=5;i>=1;i--)
		{
			for(int k=5;k>i;k--)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				System.out.print("*");
			}
			System.out.println( );
			}
*/		
		
		/*
		    * 
		   * * 
		  * * * 
		 * * * * 
		* * * * * 
				for(int i=1;i<=5;i++)
				{
					for(int k=4;k>=i;k--)
					{
						System.out.print(" ");
					}
					for(int j=1;j<=i;j++)
					{
						System.out.print("* ");
					}
					System.out.println( );
					}
		*/
					
		
/*
		* * * * * 
		 * * * * 
		  * * * 
		   * * 
		    * 
		
		for(int i=1;i<=5;i++)
		{
			for(int k=1;k<i;k++)
			{
				System.out.print(" ");
			}
			for(int j=5;j>=i;j--)
			{
				System.out.print("* ");
			}
			System.out.println( );
			}
*/
		
/*		
    * 
   * * 
  * * * 
 * * * * 
* * * * * 
 * * * * 
  * * * 
   * * 
    * 

		for(int i=1;i<=4;i++)
		{
			for(int k=4;k>=i;k--)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				System.out.print("* ");
			}
			System.out.println( );
			}
		for(int i=1;i<=5;i++)
		{
			for(int k=1;k<i;k++)
			{
				System.out.print(" ");
			}
			for(int j=5;j>=i;j--)
			{
				System.out.print("* ");
			}
			System.out.println( );
			}
*/	

		
/*		
	     *
	    **
	   ***
	  ****
	 *****
	 *****
	  ****
	   ***
	    **
	     *		
		for(int i=5;i>=1;i--)
		{
			for(int k=1;k<i;k++)
			{
				System.out.print(" ");
			}
			for(int j=5;j>=i;j--)
			{
				System.out.print("*");
			}
			System.out.println( );
			}
		for(int i=1;i<=5;i++)
		{
			for(int k=1;k<i;k++)
			{
				System.out.print(" ");
			}
			for(int j=5;j>=i;j--)
			{
				System.out.print("*");
			}
			System.out.println( );
			}
*/

/*		
	    5
	    454
	   34543
	  2345432
	 123454321
	  2345432
	   34543
	    454
	     5
		
		for(int i=5;i>=1;i--)
		{
			for(int k=1;k<i;k++)
			{
				System.out.print(" ");
			}
			int a=i;
			for(int j=5;j>=i;j--)
			{
				System.out.print(a);
				a++;
			}
			
			
			for(int j=4;j>=i;j--)
			{
				System.out.print(j);			
			}
			System.out.println();
		}
		
		
		for(int i=2;i<=5;i++)
		{
			for(int k=1;k<i;k++)
			{
				System.out.print(" ");
			}
			int a=i;
			for(int j=5;j>=i;j--)
			{
				System.out.print(a);
				a++;
			}
			
			
			for(int j=4;j>=i;j--)
			{
				System.out.print(j);				
			}
			System.out.println();
		}
*/		
		
/*		
		   1
		   212
		  32123
		 4321234
		543212345
		 4321234
		  32123
		   212
		    1	
		    
		for(int i=1;i<=5;i++)
		{
			for(int k=4;k>=i;k--)
			{
				System.out.print(" ");
			}
			int a=i;
			for(int j=1;j<=i;j++)
			{
				System.out.print(a);
				a--;
			}
			
			for(int j=2;j<=i;j++)
			{
				System.out.print(j);
				a--;
			}
			System.out.println();
		}
        

			for(int i=4;i>=1;i--)
			{
				for(int k=4;k>=i;k--)
				{
					System.out.print(" ");
				}
				int a=i;
			for(int j=1;j<=i;j++)
			{
				System.out.print(a);
				a--;
			}
			
			for(int j=2;j<=i;j++)
			{
				System.out.print(j+"");				
			}
			System.out.println();
			}
*/
/*		
 5555555555
  44444444
   333333
    2222
     11
     11
    2222
   333333
  44444444
 5555555555
 		
		for(int i=5;i>=1;i--)
		{
			for(int k=5;k>=i;k--)
			{
				System.out.print(" ");
			}
			int a=i;
		for(int j=1;j<=i;j++)
		{
			System.out.print(a);
			
		}
		
		for(int j=1;j<=i;j++)
		{
			System.out.print(a+"");				
		}
		System.out.println();
		}
		
		for(int i=1;i<=5;i++)
		{
			for(int k=5;k>=i;k--)
			{
				System.out.print(" ");
			}
			int a=i;
			for(int j=1;j<=i;j++)
			{
				System.out.print(a);
			
			}
			
			for(int j=1;j<=i;j++)
			{
				System.out.print(a);
				
			}
			System.out.println();
		}
*/		
	
/*		
		*****
		*   *
		*   *
		*   *
		*****		
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if(i==1||i==5||j==1||j==5)
				{
					System.out.print("*");
				}
					else {
						System.out.print(" ");
					}
				}
			System.out.println();
			}
*/
		
/*		
		*
		**
		* *
		*  *
		*****		
	
		for(int i=1;i<=5;i++)
			{
				for(int j=1;j<=i;j++)
				{
					if(j==1||i==5||i==j)
					{
						System.out.print("*");
					}
						else {
							System.out.print(" ");
						}
					}
				System.out.println();
				}
*/	
/*
 		 *
		  **
		   * *
		    *  *
		     *****		
		for(int i=1;i<=5;i++)
		{
			for(int k=1;k<=i;k++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				if(j==1||i==5||i==j)
				{
					System.out.print("*");
				}
					else {
						System.out.print(" ");
					}
				}
			System.out.println();
			}
*/

/*		
		*****
		*  *
		* *
		**
		*		
		for(int i=1;i<=5;i++)
		{
			for(int j=5;j>=i;j--)
			{
				if(j==5||i==1||i==j) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println( );
		}
*/
		
/*		
		 *****
		  *  *
		   * *
		    **
		     *		
		for(int i=1;i<=5;i++)
		{
			for(int k=1;k<=i;k++) {
				System.out.print(" ");
			}
			for(int j=5;j>=i;j--)
			{
				if(j==5||i==1||i==j) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println( );
		}
*/

/*
    *
   * *
  *   *
 *     *
*********		
 
		for(int i=1;i<=5;i++)
		{
			for(int k=4;k>=i;k--)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				if(j==1||i==5) {
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			for(int j=2;j<=i;j++)
			{
				if(j==1||i==5||i==j) {
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			
			System.out.println();
		}
*/
		
/*	
 *       *
  *     *
   *   *
    * *
     *
		for(int i=1;i<=5;i++)
		{
			for(int k=1;k<=i;k++) {
				System.out.print(" ");
			}
			for(int j=5;j>=i;j--)
			{
				if(j==5||i==0) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			for(int j=4;j>=i;j--)
			{
				if(j==5||i==0||i==j) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println( );
		}		
*/
/*		
	     * 
	    * * 
	   *   * 
	  *     * 
	 *       * 
	  *     *
	   *   *
	    * *
	     *		
		upper left triangle
		for(int i=1;i<=5;i++)
		{
			for(int k=4;k>=i;k--)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				if(j==1) {
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
		upper right triangle	
			for(int j=2;j<=i;j++)
			{
				if(j==1||i==j) {
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			System.out.println(" ");
		}
		
		lower left triangle
			for(int i=2;i<=5;i++)
			{
				for(int k=2;k<=i;k++) {
					System.out.print(" ");
				}
				for(int j=5;j>=i;j--)
				{
					if(j==5||i==0) {
						System.out.print("*");
					}
					else {
						System.out.print(" ");
					}
				}
			lower right triangle	
				for(int j=4;j>=i;j--)
				{
					if(j==5||i==0||i==j) {
						System.out.print("*");
					}
					else {
						System.out.print(" ");
					}
				}
			System.out.println( );	
		}
*/		

/*
		*****
		*    
		*    
		*    
		*****
		    *
		    *
		    *
		*****	
			
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if(i==1||j==1||i==5)
				{
					System.out.print("*");
				}
					else {
						System.out.print(" ");
					}
				}
			System.out.println();
			}
		
		for(int i=2;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if(i==5||j==5)
				{
					System.out.print("*");
				}
					else {
						System.out.print(" ");
					}
				}
			System.out.println();
			}
*/	
	/*
		for(int i=1;i<=5;i++)
		{
			for(int k=1;k<=i;k++) {
				System.out.print(" ");
			}
			for(int j=5;j>=i;j--)
			{
				if(j==5||i==0||i==1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			for(int j=4;j>=i;j--)
			{
				if(j==5||i==1||i==j) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println( );
		}		
		
		for(int i=2;i<=5;i++)
		{
			for(int k=4;k>=i;k--)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				if(j==1||i==5) {
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			for(int j=2;j<=i;j++)
			{
				if(j==1||i==5||i==j) {
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			
			System.out.println();
		}
	*/	
		for(int i=5;i>=1;i--)
		{
			for(int k=1;k<i;k++)
			{
				System.out.print(" ");
			}
			for(int j=5;j>=i;j--)
			{
				System.out.print("*");
			}
			System.out.println( );
			}
		for(int i=1;i<=5;i++)
		{
			for(int k=1;k<i;k++)
			{
				System.out.print(" ");
			}
			for(int j=5;j>=i;j--)
			{
				System.out.print("*");
			}
			System.out.println( );
			}
		
	}
}
	

