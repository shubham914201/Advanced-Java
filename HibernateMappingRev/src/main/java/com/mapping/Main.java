package com.mapping;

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
		Questions q=new Questions();
		          q.setQ_id(103);
		          q.setQue("wht is hibernate ? ");
		          
		          
	    Answers a=new Answers();
	            a.setAns_id(203);
	            a.setAns("it is an orm tool used to map java objects with database");
	            q.setAns(a);
	            a.setQues(q);
	           Session s=sf.openSession();
	           Transaction tx=s.beginTransaction();
	           
	           //save
	           s.persist(q);
	           s.persist(a);
	           
	           tx.commit();
	           s.close();
	           sf.close();
	           
	}
}  
