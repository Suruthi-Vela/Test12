package org.testConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcTestConnect {
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "Group", "admin");
		String query="Select * from EMP";
		PreparedStatement ps=con.prepareStatement(query);
		ResultSet re= ps.executeQuery();
		
		while (re.next()) {
			int EMPNO =re.getInt("EMPNO");
			String fname=re.getString("ENAME");
			System.out.println(EMPNO);
			System.out.println(fname);
		}
			con.close();
				
}}
