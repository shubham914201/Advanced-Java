package com.mapping;

import jakarta.persistence.Table;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
@Table(name="Answers")
public class Answers {
	   @Id
	   @Column(name="ans_id")
       private int ans_id;
       private String ans;
       
       @OneToOne(mappedBy = "ans")
       private Questions ques;
	public Answers() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Answers(int ans_id, String ans) {
		super();
		this.ans_id = ans_id;
		this.ans = ans;
	}
	public int getAns_id() {
		return ans_id;
	}
	public void setAns_id(int ans_id) {
		this.ans_id = ans_id;
	}
	public String getAns() {
		return ans;
	}
	public void setAns(String ans) {
		this.ans = ans;
	}
	public Questions getQues() {
		return ques;
	}
	public void setQues(Questions ques) {
		this.ques = ques;
	}
     
	
}
