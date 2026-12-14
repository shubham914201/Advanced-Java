package com.jdbcprogramsrevision;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class CrudOperPreparedStmt {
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
		
		
		String qry="update employeetable set ename= ? where id=?";
		PreparedStatement pstm=con.prepareStatement(qry);
		
		pstm.setString(1,"gullu");
        pstm.setInt(2,101);	
        
        	
		int rs=pstm.executeUpdate();
		System.out.println(rs+" rows effected");
		pstm.close();
		con.close();
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
	}
}
