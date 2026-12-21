package staticexample;

public class Employee {
		int id;
		String name;
		int age;
		int salary;
		static String company="wipro";

	public Employee(int id, String name, int age, int salary) {
			
			this.id = id;
			this.name = name;
			this.age = age;
			this.salary = salary;
			
		}

	public void display()
	{
		System.out.println("ID: "+id);
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println(Employee);
		
	}
	}
