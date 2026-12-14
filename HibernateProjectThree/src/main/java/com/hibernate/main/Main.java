package com.hibernate.main;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
      public static void main(String[] args) {
		Configuration con= new Configuration();
		
		con.configure("hibernate.cfg.xml");
		
		SessionFactory sf=con.buildSessionFactory();
		
		
	}
}
