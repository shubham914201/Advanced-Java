package com.mappingpkgone;
	import java.util.ArrayList;

import org.hibernate.Session;
	import org.hibernate.SessionFactory;
	import org.hibernate.Transaction;
	import org.hibernate.cfg.Configuration;

	public class Main {
	     public static void main(String[] args) {
			Configuration cfg= new Configuration();
			
			cfg.configure("hibernate.cfg.xml");
			SessionFactory sf=cfg.buildSessionFactory();
			
			//creating ques
			
			ArrayList a1=new ArrayList();
			Department d=new Department("cs");
			Faculty f1=new Faculty("abhi");
			Faculty f2=new Faculty("ravi");
			Faculty f3=new Faculty("kishan");
			
			
			        a1.add(f1);
			        a1.add(f2);
			        a1.add(f3);
			      d.setFaculty(a1);
			      
		           Session s=sf.openSession();
		           Transaction tx=s.beginTransaction();
		           
		           //save
		           s.persist(f1);
		           s.persist(f2);
		           s.persist(f3);
		           s.persist(d);
		           
		           
		           tx.commit();
		           s.close();
		           sf.close();
		           
		}
	} 
