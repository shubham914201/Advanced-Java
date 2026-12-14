package com.jdbcprograms;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

//  crud operation using batch using prepred stmt
public class CrudOperationsusingstmtbatchExTwo {
	

	     public static void main(String[] args) throws SQLException {
			
	    	 try {
	    		 Class.forName("com.mysql.cj.jdbc.Driver");
	    		 
	    		 Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm","root","root");
	    	
	    	   
	    	     
//	    	     String insert="insert into employee(sid, name, address) values(102, 'shivam patil', 'blr')";
	    	  
	    	     String insert="insert into employee(sid, name, address) values(?,? ,?)";
	    	     PreparedStatement stmt=con.prepareStatement(insert);
	    	     
	    	     stmt.setInt(1,102);
	    	     stmt.setString(2,"gullu");
	    	     stmt.setString(3,"blr");
	    	     stmt.addBatch();
	    	     
	    	     stmt.setInt(1,104);
	    	     stmt.setString(2,"arav");
	    	     stmt.setString(3,"blr");
	    	     stmt.addBatch();
	    	     
	    	     stmt.setInt(1,105);
	    	     stmt.setString(2,"rohan sir");
	    	     stmt.setString(3,"blr");
	    	     stmt.addBatch();
	    	   
	    	     
	    	     
	    	     int[] result=stmt.executeBatch();
	    	     
	    	     System.out.println("success all operatiions");
	    	     
	    	     
	    	 }catch(Exception e) {
	    		 e.printStackTrace();
	    	 }
		}
	}
