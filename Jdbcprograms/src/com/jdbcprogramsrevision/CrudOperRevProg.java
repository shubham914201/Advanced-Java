package com.jdbcprogramsrevision;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class CrudOperRevProg {
    	 //crud operation using batch using stmt
    	      public static void main(String[] args) throws SQLException {
    	 		
    	     	 try {
    	     		 Class.forName("com.mysql.cj.jdbc.Driver");
    	     		 
    	     		 Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm","root","root");
    	     	
    	     	     Statement stmt=con.createStatement();
    	     	     
    	     	     String insert="insert into employee(sid, name, address) values(108, 'ritika','blr')";
    	    	     String insert2="insert into employee(sid, name, address) values(109, 'anshika','blr')";
    	     	     stmt.addBatch(insert);
    	     	     stmt.addBatch(insert2);
    	     	     
    	     	     String update ="update employee set name='abcde' where sid=107";
    	     	     stmt.addBatch(update);
    	     	     String delete="delete from employee where sid=102";
    	     	    String delete2="delete from employee where sid=103";
    	     	     stmt.addBatch(delete);
    	     	     stmt.addBatch(delete2);
    	     	     
    	     	     int[] result=stmt.executeBatch();
    	     	     
    	     	     System.out.println("success all operatiions");
    	     	     
    	     	     
    	     	 }catch(Exception e) {
    	     		 e.printStackTrace();
    	     	 }
    	 	}
    	 }
