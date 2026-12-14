package com.hql;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
	     @Id
	     @GeneratedValue(strategy = GenerationType.IDENTITY)
         private int id;
         private String ename;
		public Employee() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Employee(String ename) {
			super();
			this.ename = ename;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getEname() {
			return ename;
		}
		public void setEname(String ename) {
			this.ename = ename;
		}
        
		public String toString() {
			return this.id+" "+this.ename;
		}
         
}
