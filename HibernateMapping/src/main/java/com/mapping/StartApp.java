package com.mapping;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class StartApp {
	
	public static void main(String[] args) {
		
	
  Session session=HibernateUtil.getsessionfactory().openSession();
  Transaction tx=session.beginTransaction();
  
    Address a=new Address();
      a.setCity("bangalore");
      a.setPincode(1234);
      
	Student s=new Student();
	s.setName("gullu");
	s.setAddress(a);
	a.setStudent(s);
	
	session.persist(s);
	
	System.out.println("Student: " + s.getName());

	System.out.println("City: " +
	    s.getAddress().getCity());

	System.out.println("Pincode: " +
	    s.getAddress().getPincode());

	System.out.println("Student from Address: " +
	    a.getStudent().getName());
	tx.commit();
	
	System.out.println("inserted successcfully");
   }	
}
