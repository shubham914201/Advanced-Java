package com.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

//crud operation using batch using stmt
public class CrudOperationsusingstmtbatch {
     public static void main(String[] args) throws SQLException {
		
    	 try {
    		 Class.forName("com.mysql.cj.jdbc.Driver");
    		 
    		 Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm","root","root");
    	
    	     Statement stmt=con.createStatement();
    	     
//    	     String insert="insert into employee(sid, name, address) values(102, 'shivam patil', 'blr')";
    	  
    	     String insert="insert into employee(sid, name, address) values(103, 'akhil' , blr)";
    	     stmt.addBatch(insert);
    	     String update="update employee set name= 'abc' where sid=101";
    	     stmt.addBatch(update);
    	     String delete="delete from employee where sid=102";
    	     stmt.addBatch(delete);
    	     
    	     
    	     int[] result=stmt.executeBatch();
    	     
    	     System.out.println("success all operatiions");
    	     
    	     
    	 }catch(Exception e) {
    		 e.printStackTrace();
    	 }
	}
}
