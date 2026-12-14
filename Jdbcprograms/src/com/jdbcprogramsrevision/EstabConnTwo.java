package com.jdbcprogramsrevision;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EstabConnTwo {
   public static void main(String[] args) throws SQLException{
	
	   try {
		// load and register driver
		   Class.forName("com.mysql.cj.jdbc.Driver");
		   
		// establish connection
		   Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm","root","root");
		   
	    // create statement
		   
		   Statement stm=con.createStatement();
		   
		//  sql query
		 /*  String query= "insert into employeetable(id, ename, salary) values(101, 'gullu', 20000.0)";
		 */
		   String query= "select * from employeetable";
		   ResultSet rs=stm.executeQuery(query);
		   
		   while(rs.next()) {
			   System.out.println(rs.getInt("id"));
			   System.out.println(rs.getString("ename"));
			   System.out.println(rs.getDouble("salary"));
		   }
		   System.out.println(rs+" rows effected");
		   stm.close();
		   con.close();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
}
}
