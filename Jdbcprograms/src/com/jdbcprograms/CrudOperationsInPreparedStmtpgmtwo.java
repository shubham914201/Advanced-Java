package com.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/* update operation in PreparedStatement*/
public class CrudOperationsInPreparedStmtpgmtwo {
public static void main(String[] args) throws SQLException{
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm","root","root");
			
			String Query="update employee set address=? where sid=?";
			PreparedStatement pstm=con.prepareStatement(Query);
			
			pstm.setString(1,"vijaynagarblr");
			pstm.setInt(2,102);
//			pstm.setString(3, "blr");
			
			int row=pstm.executeUpdate();
			
			System.out.println(row+" rows inserted");
			
			pstm.close();
			con.close();
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}
