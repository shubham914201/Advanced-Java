package com.hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class StartApp {
   public static void main(String[] args) {
	   
	Session session=HibernateUtil.getsessionfactory().openSession();
   
 /*    String sql="from Employee";
     Query res=session.createQuery(sql);
     List<String> r= res.list();
     
     for(String string: r) {
    	 System.out.println(string);
     }
     
     */
     
 
	
	  // inserting data in employee
	
	/*
	try {
	Employee e=new Employee();
	e.setEname("gullu");
	
	session.persist(e);
	Transaction tx=session.beginTransaction();
	tx.commit();
	}catch(Exception e) {
		e.printStackTrace();
	}
   */
	
//	 * showing details of employee like select cmmd
/*	String hql="from Employee where id=1";
	Query<Employee> re=session.createQuery(hql);
	List<Employee> result= re.list();
    
    for(Employee e: result) {
   	 System.out.println(e);
    }
*/	
	/* delete operation in hibernate
	 * 
	 * 
	Transaction tx=session.beginTransaction();
	String hql="delete from Employee where id=1";
	Query<Employee> re=session.createQuery(hql);
	re.executeUpdate();
	tx.commit();
	
	*/
    }
   }
