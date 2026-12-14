package com.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.Employee;


public class Main {
    public static void main(String[] args) {
    	
    	//1.load configuration file
		Configuration cgf=new Configuration();
		     cgf.configure("hibernate.cfg.xml");
		     
		//2.build session factory
		     
		     SessionFactory sf=cgf.buildSessionFactory();
		
		//3. create the session
		     
		     Session session=sf.openSession();
		     
//		 4.  begin transiction
		     
		     Transaction tx=session.beginTransaction();
		     
		     Employee e1=new Employee("sachin",40000.0);
		     Employee e2=new Employee("akhil",60000.0);
		     
		     session.persist(e1);
		     session.persist(e2);
		     System.out.println("employee data inserted");
		     tx.commit();
		     session.close();
		
	}
} 
