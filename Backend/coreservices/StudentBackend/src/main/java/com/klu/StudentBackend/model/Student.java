package com.klu.StudentBackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table

public class Student {
      
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long sid;
	@Column
	private String sname;
	@Column
	private String srollno;
	//getters and setters
	public long getSid() {
		return sid;
	}
	public void setSid(long sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getSrollno() {
		return srollno;
	}
	public void setSrollno(String srollno) {
		this.srollno = srollno;
	}
	

	
	
	
}
