package com.hibernatemapping;

import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Department {
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
      private int dept_id;
      private String dname;
      
      @OneToMany(mappedBy = "Department",
    		  cascade = CascadeType.ALL)
      private List<Faculty> faculties;
	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Department(String dname) {
		super();
		this.dname = dname;
	}
	public int getDept_id() {
		return dept_id;
	}
	public void setDept_id(int dept_id) {
		this.dept_id = dept_id;
	}
	public String getDname() {
		return dname;
	}
	public void setDname(String dname) {
		this.dname = dname;
	}
	public List<Faculty> getFaculties() {
		return faculties;
	}
	public void setFaculties(List<Faculty> faculties) {
		this.faculties = faculties;
	}

	
}
	