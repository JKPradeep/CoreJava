package jdbcDemo;

import java.sql.*;

public class SelectQuery {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub


		String url = "jdbc:mysql://localhost:3306/studentdb";
		String username = "root";
		String password = "1234";
		String query = "select * from student_details";
		
		Connection con = DriverManager.getConnection(url, username, password);
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(query);
		
		while(rs.next())
		{
//			System.out.println(rs.getInt(1) + " "+ rs.getString(2));  // Using Column No
			System.out.println(rs.getInt("rollNo") +" : "+ rs.getString("stdName"));  // Using Column Name
		}
		
		st.close();
		con.close();
	}

}
