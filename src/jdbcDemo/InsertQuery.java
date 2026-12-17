package jdbcDemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertQuery {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub

		String url = "jdbc:mysql://localhost:3306/studentdb";
		String username = "root";
		String password = "1234";
		String query = "insert into student_details values (?, ?)";

		Connection con = DriverManager.getConnection(url, username, password);
		PreparedStatement pst = con.prepareStatement(query);
		pst.setInt(1, 6);
		pst.setString(2, "Ram");
		int count = pst.executeUpdate();
		
		System.out.println(count + " no. of rows effected");
		
		pst.close();
		con.close();

	}

}
