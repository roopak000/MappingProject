package com.tka.july21;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="subject", schema="ipl2025db")
public class Subject {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int sid;
	private String sname;
	
	@ManyToOne()
	@JoinColumn(name="student_rollno", referencedColumnName = "rollno")
	private Student student;
	
	
	
	public Subject() {
		super();
	}
	
	public Subject(int sid, String sname) {
		super();
		this.sid = sid;
		this.sname = sname;
	}
	
	public int getSid() {
		return sid;
	}
	
	public void setSid(int sid) {
		this.sid = sid;
	}
	
	public String getSname() {
		return sname;
	}
	
	public void setSname(String string) {
		this.sname = string;
	}	

	@Override
	public String toString() {
		return "Subject [sid=" + sid + ", sname=" + sname + "]";
	}
	
}