package com.mappingpkgone;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Faculty {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
	private String facultyName;
	
	private Department dept;
	public Faculty() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Faculty(String facultyName) {
		super();
		this.facultyName = facultyName;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFacultyName() {
		return facultyName;
	}
	public void setFacultyName(String facultyName) {
		this.facultyName = facultyName;
	}
	
	
}
