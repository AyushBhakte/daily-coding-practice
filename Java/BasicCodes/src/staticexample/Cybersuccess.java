package staticexample;

public class Cybersuccess {
  
	static {
		String batch = "91/62";
		System.out.println("Your Batch Code is: "+batch);
		System.out.println("Static Block Executed!");
	}
	
   static String name="Cyber Success";
   String address = "Deccan Gymkhana";
   int zipcode = 411004;
	public static void main(String[] args) {
		System.out.println("Static main method");
		System.out.println(name);
		Cybersuccess cs = new Cybersuccess();
		System.out.println(cs.address);
		Cybersuccess.display();
	}
	
	public static void display()
	{
		System.out.println(name+"is within static method");
	}

}
