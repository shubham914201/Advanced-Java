package com.jdbcprograms;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Callablesttamentpgm {
public static void main(String[] args) throws SQLException {
	 try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm", "root", "root");
		
		//stored procedure
		CallableStatement cal=con.prepareCall("{call abc}");
		
		ResultSet res=cal.executeQuery();
		while(res.next())
		{
			System.out.println(res.getInt(1));
			System.out.println(res.getString(2));
			System.out.println(res.getString(3));
			
		}
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
