package jdbcStudentDaoDemo;

import java.sql.*;

public class StudentDAO {

	String url = "jdbc:mysql://localhost:3306/studentrepo";
	String username = "root";
	String password = "1234";

	String query;

	Connection con = null;

	public void connect() throws SQLException {

		con = DriverManager.getConnection(url, username, password);
	}

	public Student getStudent(int studentId) throws SQLException {

		query = "select * from student_dtls where sId = " + studentId;
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(query);
		rs.next();
		String name = rs.getString("sName");

		Student s = new Student();

		s.setsId(studentId);
		s.setsName(name);

		return s;
	}

	public void addStudent(Student s) throws SQLException {

		query = "insert into student_dtls values (?, ?)";

		PreparedStatement pst = con.prepareStatement(query);
		pst.setInt(1, s.getsId());
		pst.setString(2, s.getsName());
		pst.executeUpdate();
	}
}
