package com.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class Main {
     public static void main(String[] args) {
          Session session=HibernateUtil.getSessionFactory().openSession();
          
          Transaction tx=session.beginTransaction(); 
          Student s=new Student();
          s.setRegNo(2141011100);
          s.setSname("Abhishek kr");
          
          Course c=new Course();
          c.setCname("Computer Networks");
          s.setCourse(c);
          System.out.println(s);
          session.persist(s);
          tx.commit();
          session.close();
	}        
}
