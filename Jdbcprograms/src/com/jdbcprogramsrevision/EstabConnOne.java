package com.jdbcprogramsrevision;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class EstabConnOne {
     public static void main(String[] args) {
    	 
    	 try {
    		 
    		 // load and register driver
    		 
		     Class.forName("com.mysql.cj.jdbc.Driver");
		     
		     // establish connection 
		     
		     Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm", "root", "root");
		     
		     // create statement
		     
		     Statement stmt=con.createStatement();
		     
		     String qry="select * from emp1";
		     
		     ResultSet rs=stmt.executeQuery(qry);
		     
		     while(rs.next()) {
		    	 String name=rs.getString("name");
		    	 int empid=rs.getInt("empid");
		    	 int address=rs.getInt("address");
		    	 
		    	 System.out.println("name: "+name+" empid: "+empid+" address: "+address);
		     }
		     
		     System.out.println("succefully implememted create dml query");
		   
    	 }catch(Exception e) {
    		e.printStackTrace(); 
    	 }
	}
}
