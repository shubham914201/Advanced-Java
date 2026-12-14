package com.hibernate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {
	   @Id
	   @GeneratedValue(strategy= GenerationType.IDENTITY)
	   @Column(name="cid")
       private int cid;
       private String cname;
       
       
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
       
       
}
