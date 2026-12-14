package com.hibernatemapping;
import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

public class StartApp {
	public static void main(String[] args) {
		
           Session session=HibernateUtil.getsessionfactory().openSession();
           Transaction tx=session.beginTransaction();
           
           Department d = new Department("Computer Science");
           Faculty f1 = new Faculty("Rahul", d);
           Faculty f2 = new Faculty("Amit", d);
           Faculty f3 = new Faculty("Priya", d);
           
           d.setFaculties(Arrays.asList(f1,f2,f3));
           
           session.persist(d);

           tx.commit();

           session.close();
   }	
}

