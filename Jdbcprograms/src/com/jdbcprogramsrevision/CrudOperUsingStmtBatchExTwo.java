package com.jdbcprogramsrevision;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class CrudOperUsingStmtBatchExTwo {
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
	  		
	  		//Insert batch
	  		String qry="insert into employeetable(id, ename, salary) values(?,?,?)";
	  		PreparedStatement pstm=con.prepareStatement(qry);
	  		
	          pstm.setInt(1,106);
	          pstm.setString(2,"anuman");
	          pstm.setDouble(3,32000.0);
	          pstm.addBatch();
	          
	          pstm.setInt(1,107);
	          pstm.setString(2,"ritika");
	          pstm.setDouble(3,45000.0);
	          pstm.addBatch();
	          
	          pstm.setInt(1,108);
	          pstm.setString(2,"madhava");
	          pstm.setDouble(3,75000.0);
	          pstm.addBatch();
	         
	          int[] insertBatch=pstm.executeBatch();
	          System.out.println(insertBatch+" rows effected");
	          // update batch
	          
	          String qry2="update employeetable set ename= ? where id=?";
	          PreparedStatement pstm1=con.prepareStatement(qry2);
	          
	          pstm1.setString(1,"rahul");
	          pstm1.setInt(2,106);
	          pstm1.addBatch();
	          
	        int[] updateBatch=pstm1.executeBatch();
	        System.out.println(updateBatch+" rows effected");
	  		pstm.close();
	  		con.close();
	      	}catch(Exception e) {
	      		e.printStackTrace();
	      	}
		}
	}
