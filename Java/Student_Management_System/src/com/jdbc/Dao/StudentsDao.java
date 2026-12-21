	package com.jdbc.Dao;
	
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.sql.SQLException;

	import com.jdbc.model.Students;

	public class StudentsDao {
		Connection con;

		private Connection getConnection() {
			String url = "jdbc:mysql://localhost:3306/student_mangement";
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

		public void saveStudent(Students student) {
			Connection con = getConnection();
			try {
				PreparedStatement pstmt = con
						.prepareStatement("insert into students(name,course,fees,city) values(?,?,?,?)");
				pstmt.setString(1, student.getName());
				pstmt.setString(2, student.getCourse());
				pstmt.setDouble(3, student.getFee());
				pstmt.setString(4, student.getCity());
				pstmt.executeUpdate();
				System.out.println("Record inserted sucessfully");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		public void updateStudent(int id, String name) {
			Connection con = getConnection();
			try {
				PreparedStatement pstmt = con.prepareStatement("update students set name = ? where id=?");
				pstmt.setString(1, name);
				pstmt.setInt(2, id);

				pstmt.executeUpdate();
				System.out.println("Record inseerted sucessfully");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		public void deleteStudent(int id) {
			Connection con = getConnection();

			try {
				PreparedStatement pstmt = con.prepareStatement("delete from students where id=?");
				pstmt.setInt(1, id);
				pstmt.executeUpdate();

				System.out.println("Record deleted sucessfully");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		public void viewAllStudents() {
			Connection con = getConnection();
			try {
				PreparedStatement pstmt = con.prepareStatement("select * from students");

				ResultSet rs = pstmt.executeQuery();

				while (rs.next()) {
					System.out.print(rs.getInt("id") + " ");
					System.out.print(rs.getString("name") + " ");
					System.out.print(rs.getString("course") + " ");
					System.out.print(rs.getString("fees") + " ");
					System.out.print(rs.getString("city") + " ");

					System.out.println();
				}

			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		public void findStudentById(int id) {

			Connection con = getConnection();

			try {

				PreparedStatement pstmt = con.prepareStatement("select * from students where id=?");

				pstmt.setInt(1, id);

				ResultSet rs = pstmt.executeQuery();

				if (rs.next()) {
					System.out.print(rs.getInt("id") + " ");
					System.out.print(rs.getString("name") + " ");
					System.out.print(rs.getString("course") + " ");
					System.out.print(rs.getDouble("fees") + " ");
					System.out.print(rs.getString("city") + " ");

					System.out.println();
				} else {
					System.out.println("Student not found");
				}

			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
			
		public void countStudents() {

			Connection con = getConnection();

			try {

				PreparedStatement pstmt = con.prepareStatement("select count(*) as total from students");

				ResultSet rs = pstmt.executeQuery();

				if (rs.next()) {
					System.out.println("Total Students : " + rs.getInt("total"));
				}

			} catch (SQLException e) {
				e.printStackTrace();
			}
			

		}
	}

