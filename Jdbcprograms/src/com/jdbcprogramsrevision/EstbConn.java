package com.jdbcprogramsrevision;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class EstbConn {
     public static void main(String[] args) throws SQLException{
		try {
			// load and register driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		    // establish the connection jdbc:mysql://localhost:3306/backendpgm
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm","root","root");
			
			//  write query
			
			String query="create table emp1( name varchar(20), empid int, address int)";
			
			String query1="insert into emp1(name, empid, address) values('shubham kumar', 101, '1')";
			//  create statement
			Statement stmt=con.createStatement();
			
			// execute query
			int rs=stmt.executeUpdate(query1);
			
		     System.out.println("db created successfully");
		     
		   //  close connection
		     
		     stmt.close();
		     con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
