package com.hibernate.entity;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
      public static void main(String[] args) {
		
//    	  1. configuration
    	  Configuration cfg= new Configuration();
    	  cfg.configure("hibernate.cfg.xml");
    	  
//    	  2.  session factory
    	  
    	  SessionFactory sf=cfg.buildSessionFactory();
    	  
//    	  3. session
    	  
    	  Session session= sf.openSession();
    	  
    	  // 4. Transaction
          Transaction tx = session.beginTransaction();
          
          System.out.println("maped object");
	}
}
