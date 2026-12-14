package com.hibernate;

import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
        private  static SessionFactory sf;
        
        static {
        	try {
        	sf=new Configuration().configure("com.hibernate.xml").buildSessionFactory();
        	}catch(HibernateException e) {
        		e.printStackTrace();
        	}
        }
        
        public static SessionFactory getSessionFactory() {
        	return sf;
        }
}
