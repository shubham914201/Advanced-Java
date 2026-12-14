package com.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EstablishConnectionOne {
     public static void main(String[] args) throws  SQLException{
		// load and register driver
    	 
    	 try {
    		 Class.forName("com.mysql.cj.jdbc.Driver");
    		 
//    		 make connection
    		 
    		 Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm", "root","root");
    		 
    		 // create statement
    		 
    		 Statement stm=con.createStatement();
    		 
//    		 String query="alter table student add (cllgName varchar(20), phoneNo int)";
    		 
//    		 String query="Insert into student(id,name,address,cllgName,phoneNo) values(101, 'shubham kr', 'bokaro', 'iter', 914201)";
    		 
    		 String query="select * from student";
    		 
    		 // execute query
//    		 int rs=stm.executeUpdate(query);
    		 
    		 ResultSet rs=stm.executeQuery(query);
    		 while(rs.next()) {
    			 int id=rs.getInt("id");
    			 String s1=rs.getString("name");
    			 String s2=rs.getString("address");
    			 String s3=rs.getString("cllgName");
    			 int phoneNo=rs.getInt("phoneNo");
    			 
    			 System.out.println(id+" "+s1+" "+s2+" "+s3+" "+phoneNo);
    		 }
    		  System.out.println("createStattemnt successfully executed");
    	 }catch(Exception e) {
    		    
    		 
    		 e.printStackTrace();
    	 }
	}
}
