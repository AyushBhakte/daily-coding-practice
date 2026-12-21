package staticexample;

public class MainEmployee {

	public static void main(String[] args) {
		Employee emp1 = new Employee(101,"Sidhart",30,1001);
		Employee emp2 = new Employee(202,"Nitin",28,12000);
		Employee emp3 = new Employee(303,"Aishwarya",35,40000);
	
	emp1.display();
	emp2.display();
	emp3.display();
	
	System.out.println("-------------");
	System.out.println(Employee.company);
	}

}
