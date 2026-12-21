package mathclassExample;

public class mathclass {

	public static void main(String[] args) {
		// for power
//      double a=4.6;
//		double p=Math.pow(a, 7);
//		System.out.println(p);

		// square root
//		double a=4;
//		double p=Math.sqrt(a);
//		System.out.println(p);

		// cube root
//		double a = 9261;
//		double p = Math.cbrt(a);
//		System.out.println(p);

		// PI,Exponent,TAU		
//		System.out.println(Math.PI);
//		System.out.println(Math.E);
//		System.out.println(Math.TAU);
//	
	
		// Absolute Number
//		System.out.println(Math.abs(6));
	
	    // Trigonometry sin,cos,tan
//		System.out.println(Math.sin(1));
//		System.out.println(Math.cos(10));
//		System.out.println(Math.tan(10));
		
		// log
//		System.out.println(Math.log(10));
		
		//floor,ceil and round
		//floor
//		double d = 123.13;
//		double a = Math.floor(d);
//		System.out.println(a);
		
		//ceil
//		double d =123.00001;
//		double a =Math.ceil(d);
//		System.out.println(a);
		
		//round
//		double s =123.50;
//		double a = Math.round(s);
//		System.out.println(a);
		
		//max and min
//		double a =123.345;
//		double b = 987.876;
//		System.out.println(Math.min(a, b));
//		System.out.println(Math.max(a, b));
		
		//random method
//		double d=Math.random()*6+1;
//		System.out.println((int)d);
	
//		write a code to generate a 4 digit OTP
	for(int i=1;i<=6;i++)
	{
		double d = Math.random()*10;
		System.out.print((int)d);

	}
	}
}

