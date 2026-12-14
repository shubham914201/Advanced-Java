package com.hibernate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="employee")
public class Employee {
	
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
	  @Column(name="ename")
	private String name;
	  @Column(name="salary")
    private double salary;
      public Employee() {
  		super();
  		// TODO Auto-generated constructor stub
  	}
      
      public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary=salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public double getSalary() {
		return salary;
	}
      
}
