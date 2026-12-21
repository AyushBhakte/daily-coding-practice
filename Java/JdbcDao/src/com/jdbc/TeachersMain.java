package com.jdbc;

import com.jdbc.dao.TeachersDao;
import com.jdbc.model.Teachers;
public class TeachersMain {

	public static void main(String[]args) {
		Teachers t1 = new Teachers("Sandesh","Ad.Java","Worst");
		Teachers t2 = new Teachers("Sidharth","CoreJava","Good");
		
		TeachersDao dao = new TeachersDao();
//		dao.saveTeacher(t1);
//		dao.saveTeacher(t2);
//		dao.updateTeacher(2, "Sidharth");
		dao.findAllTeachers();
	
	}
	
}
