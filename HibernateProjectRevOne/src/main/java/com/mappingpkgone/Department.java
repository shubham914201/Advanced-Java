package com.mappingpkgone;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class Department {
	   @Id
	   @GeneratedValue(strategy = GenerationType.IDENTITY)
       private int id;
	   private String name;
	   
	   @OneToMany
	   @JoinColumn(name ="dept_id")
	   private List<Faculty> faculty;
	  public Department() {
		super();
		// TODO Auto-generated constructor stub
	  }
	  public Department(String name) {
		super();
		this.name = name;
	  }
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Faculty> getFaculty() {
		return faculty;
	}
	public void setFaculty(List<Faculty> faculty) {
		this.faculty = faculty;
	}
	  
	  
	
	
}
