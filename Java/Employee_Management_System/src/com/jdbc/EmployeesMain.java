package com.jdbc;
import java.util.Scanner;

import com.jdbc.dao.EmployeesDao;
import com.jdbc.model.Employees;


public class EmployeesMain {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeesDao dao = new EmployeesDao();
        
        
        while (true) {

            System.out.println("\n===== Employees MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employees");
            System.out.println("2. Update Employees");
            System.out.println("3. Delete Employees");
            System.out.println("4. Display All Employees");
            System.out.println("5. Find Employees By ID");
            System.out.println("6. Display Highest Salary Employee");
            System.out.println("7. Sort Employees By Salary");
            System.out.println("8. Count Total Employees");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {

            case 1:

            	Employees s = new Employees();
                sc.nextLine(); // consume newline

                System.out.print("Enter Name: ");
                s.setName(sc.nextLine());

                System.out.print("Enter Department: ");
                s.setDepartment(sc.nextLine());

                System.out.print("Enter Salary: ");
                s.setSalary(sc.nextDouble());

                sc.nextLine();

                System.out.print("Enter Email: ");
                s.setEmail(sc.nextLine());

                dao.saveEmployees(s);
                break;

            case 2:

                System.out.print("Enter Employees ID: ");
                int updateId = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                dao.updateEmployees(updateId, name);
                break;

            case 3:

                System.out.print("Enter Employees ID to Delete: ");
                int deleteId = sc.nextInt();

                dao.deleteEmployees(deleteId);
                break;

            case 4:

                dao.viewAllEmployees();
                break;

            case 5:

                System.out.print("Enter Employees ID: ");
                int searchId = sc.nextInt();

                dao.findEmployeesById(searchId);
                break;

            case 6:
                dao.displayHighestSalaryEmployee();
                break;
                
                
            case 7:
                dao.sortEmployeesBySalary();
                break;
            	
            	
            case 8:

                dao.countEmployees();
                break;

            case 9:

                System.out.println("Thank You!");
                sc.close();
                System.exit(0);

            default:

                System.out.println("Invalid Choice!");
            }
        }
    }
}

