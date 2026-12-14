package com.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


//  create, alter oprn in Statement Interface
public class EstablishConnection {
    public static void main(String[] args) throws SQLException {
		
    	
	   try {
		// load and register the driver
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        
	        // establish connection bw the java and database
	        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm","root","root");

	        
	        //create statement
	        
	        Statement stm=con.createStatement();
	        
	        // 4. Write SQL query

//	        String query="table employee(id int, name varchar(20))";
	        
	        String query="alter table employee rename column id to sid";
	        
	        // 5. Execute SQL query
	        int rs=stm.executeUpdate(query);
	        System.out.println("db created successfully");
	        
	        
	     // 6. Close resources
            stm.close();
            con.close();
	      }
	       catch(ClassNotFoundException e)
	      {
		     e.printStackTrace();
	      }
    }
}
