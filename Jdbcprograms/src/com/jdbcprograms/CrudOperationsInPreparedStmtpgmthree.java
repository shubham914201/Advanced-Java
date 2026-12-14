package com.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/* delete operation in PreparedStatement*/
public class CrudOperationsInPreparedStmtpgmthree {
     public static void main(String[] args) {
    	 try {
 			Class.forName("com.mysql.cj.jdbc.Driver");
 			
 			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm","root","root");
 			
 			String Query="delete from employee where sid=?";
 			PreparedStatement pstm=con.prepareStatement(Query);
 			
 			pstm.setInt(1,102);
 			
 			int row=pstm.executeUpdate();
 			
 			System.out.println(row+" rows inserted");
 			
 			pstm.close();
 			con.close();
 			
 			
 		}catch(Exception e){
 			e.printStackTrace();
 		}
	}
}
