package com.jdbc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.jdbc.model.Employees;

public class EmployeesDao {

	Connection con;

	private Connection getConnection() {
		String url = "jdbc:mysql://localhost:3306/employee_management";
		String user = "root";
		String pass = "root";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(url, user, pass);
			return con;

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public void saveEmployees(Employees employees) {
		Connection con = getConnection();
		try {
			PreparedStatement pstmt = con
					.prepareStatement("insert into employees(name,department,salary,email) values(?,?,?,?)");
			pstmt.setString(1, employees.getName());
			pstmt.setString(2, employees.getDepartment());
			pstmt.setDouble(3, employees.getSalary());
			pstmt.setString(4, employees.getEmail());
			pstmt.executeUpdate();
			System.out.println("Record inserted sucessfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void updateEmployees(int id, String name) {
		Connection con = getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement("update employees set name = ? where id=?");
			pstmt.setString(1, name);
			pstmt.setInt(2, id);

			pstmt.executeUpdate();
			System.out.println("Record inseerted sucessfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void deleteEmployees(int id) {
		Connection con = getConnection();

		try {
			PreparedStatement pstmt = con.prepareStatement("delete from employees where id=?");
			pstmt.setInt(1, id);
			pstmt.executeUpdate();

			System.out.println("Record deleted sucessfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void viewAllEmployees() {
		Connection con = getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement("select * from employees");

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				System.out.print(rs.getInt("id") + " ");
				System.out.print(rs.getString("name") + " ");
				System.out.print(rs.getString("department") + " ");
				System.out.print(rs.getString("salary") + " ");
				System.out.print(rs.getString("email") + " ");

				System.out.println();
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void findEmployeesById(int id) {

		Connection con = getConnection();

		try {

			PreparedStatement pstmt = con.prepareStatement("select * from employees where id=?");

			pstmt.setInt(1, id);

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				System.out.print(rs.getInt("id") + " ");
				System.out.print(rs.getString("name") + " ");
				System.out.print(rs.getString("department") + " ");
				System.out.print(rs.getDouble("salary") + " ");
				System.out.print(rs.getString("email") + " ");

				System.out.println();
			} else {
				System.out.println("Employee not found");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
		
	public void displayHighestSalaryEmployee() {
		Connection con = getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement("select * from employees order by salary desc limit 1");

			ResultSet rs = pstmt.executeQuery();

	        if (rs.next()) {
	        	System.out.println("\n Highest Salary of Employee");
	        	System.out.print(rs.getInt("id") + " ");
				System.out.print(rs.getString("name") + " ");
				System.out.print(rs.getString("department") + " ");
				System.out.print(rs.getDouble("salary") + " ");
				System.out.print(rs.getString("email") + " ");

				System.out.println();
				}

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	public void sortEmployeesBySalary() {

		Connection con = getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement("select * from employees by salary ");

			ResultSet rs = pstmt.executeQuery();

	        while (rs.next()) {
				System.out.print(rs.getInt("id") + " ");
				System.out.print(rs.getString("name") + " ");
				System.out.print(rs.getString("department") + " ");
				System.out.print(rs.getDouble("salary") + " ");
				System.out.print(rs.getString("email") + " ");

				System.out.println();
				}

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void countEmployees() {

		Connection con = getConnection();

		try {

			PreparedStatement pstmt = con.prepareStatement("select count(*) as total from employees");

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				System.out.println("Total employees : " + rs.getInt("total"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		

	}
}


