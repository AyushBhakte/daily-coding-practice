	package com.jdbc;

	import java.util.Scanner;

	import com.jdbc.Dao.StudentsDao;
	import com.jdbc.model.Students;

	public class StudentsMain {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        StudentsDao dao = new StudentsDao();

	        while (true) {

	            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
	            System.out.println("1. Add Student");
	            System.out.println("2. Update Student");
	            System.out.println("3. Delete Student");
	            System.out.println("4. Display All Students");
	            System.out.println("5. Find Student By ID");
	            System.out.println("6. Count Total Students");
	            System.out.println("7. Exit");

	            System.out.print("Enter your choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {

	            case 1:

	                Students s = new Students();

	                sc.nextLine(); // consume newline

	                System.out.print("Enter Name: ");
	                s.setName(sc.nextLine());

	                System.out.print("Enter Course: ");
	                s.setCourse(sc.nextLine());

	                System.out.print("Enter Fees: ");
	                s.setFee(sc.nextDouble());

	                sc.nextLine();

	                System.out.print("Enter City: ");
	                s.setCity(sc.nextLine());

	                dao.saveStudent(s);
	                break;

	            case 2:

	                System.out.print("Enter Student ID: ");
	                int updateId = sc.nextInt();

	                sc.nextLine();

	                System.out.print("Enter New Name: ");
	                String name = sc.nextLine();

	                dao.updateStudent(updateId, name);
	                break;

	            case 3:

	                System.out.print("Enter Student ID to Delete: ");
	                int deleteId = sc.nextInt();

	                dao.deleteStudent(deleteId);
	                break;

	            case 4:

	                dao.viewAllStudents();
	                break;

	            case 5:

	                System.out.print("Enter Student ID: ");
	                int searchId = sc.nextInt();

	                dao.findStudentById(searchId);
	                break;

	            case 6:

	                dao.countStudents();
	                break;

	            case 7:

	                System.out.println("Thank You!");
	                sc.close();
	                System.exit(0);

	            default:

	                System.out.println("Invalid Choice!");
	            }
	        }
	    }
	}

