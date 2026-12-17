package jdbcStudentDaoDemo;

import java.sql.SQLException;

public class StudentMain {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub

		
		StudentDAO dao = new StudentDAO();
		
		//connection
		dao.connect();
		
		// Fetch Student
		Student s1 = dao.getStudent(2);
		System.out.println(s1.getsName());
		
		// Add Student
		Student s2 = new Student();
		s2.setsId(15);
		s2.setsName("Jaya");
		dao.addStudent(s2);
		
	}

}
