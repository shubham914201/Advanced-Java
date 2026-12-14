package com.mapping;

import jakarta.persistence.Table;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
@Table(name="Questions")
public class Questions {
	   @Id
	   @Column(name="q_id")
       private int q_id;
       private String que;
       
       @OneToOne
       private Answers ans;
       
	   public Questions() {
		super();
		// TODO Auto-generated constructor stub
	   }

	  public Questions(int q_id, String que, Answers ans) {
		super();
		this.q_id = q_id;
		this.que = que;
		this.ans = ans;
	  }

	  public int getQ_id() {
		return q_id;
	  }

	  public void setQ_id(int q_id) {
		this.q_id = q_id;
	  }

	  public String getQue() {
		return que;
	  }

	public void setQue(String que) {
		this.que = que;
	}

	public Answers getAns() {
		return ans;
	}

	public void setAns(Answers ans) {
		this.ans = ans;
	}
       
       
}
