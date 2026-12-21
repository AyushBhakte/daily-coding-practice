package functions;

public class Classes {
	// the main method will always execute flow start from 
	//main method and exit also in main method. 
	
	// main method
	public void display()
	{
		System.out.println("Hardwork");
	}
	
	//extra main method 
	public static void main(String[] args) 
	{
		Classes s =new Classes();
		s.display();//control will move to display
		System.out.println("Duniya");
	}
}
