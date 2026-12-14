package com.jdbcprogramsrevision;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class CrudOperUsingStmtBatch {
      public static void main(String[] args) {
    	  
    	  try {
    		// load and register driver
  		Class.forName("com.mysql.cj.jdbc.Driver");
  		// create connection
  		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm","root","root");
  		
  		// create prepared statement
  		/*
  		String qry="insert into employeetable(id, ename, salary) values(?,?,?)";
  		PreparedStatement pstm=con.prepareStatement(qry);
  		
  		pstm.setInt(1,103);
  		pstm.setString(2,"akhil");
  		pstm.setDouble(3,25000.0);
  		
  		*/
  		/*
  		String qry="delete from employeetable where id= ?";
  		
  		PreparedStatement pstm=con.prepareStatement(qry);
  		
  		pstm.setInt(1,102);
  		*/
  		
  		
  		String qry="insert into employeetable(id, ename, salary) values(?,?,?)";
  		PreparedStatement pstm=con.prepareStatement(qry);
  		
          pstm.setInt(1,103);
          pstm.setString(2,"ravi");
          pstm.setDouble(3,30000.0);
          pstm.addBatch();
          
          pstm.setInt(1,104);
          pstm.setString(2,"kriti");
          pstm.setDouble(3,40000.0);
          pstm.addBatch();
          
          pstm.setInt(1,105);
          pstm.setString(2,"annu");
          pstm.setDouble(3,50000.0);
          pstm.addBatch();
          	
  		int[] rs=pstm.executeBatch();
  		System.out.println(rs+" rows effected");
  		pstm.close();
  		con.close();
      	}catch(Exception e) {
      		e.printStackTrace();
      	}
	}
}
