package com.hibernatemapping;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Faculty {
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
      private int id;
      private String name;
      
      @ManyToOne
      @JoinColumn(name="dept_id")
      private Department department;

	public Faculty() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Faculty(String name, Department department) {
		super();
		this.name = name;
		this.department = department;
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

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}
      
      
}
