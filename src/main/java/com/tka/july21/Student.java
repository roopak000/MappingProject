package com.tka.july21;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="student", schema="ipl2025db")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int rollno;
	private String name;
	private int marks;
	
	//Assuming address is another entity class
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="address_id", referencedColumnName = "aid")
	private Address address;
	
	//Assuming subject is another entity class
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name="student_rollno")
	private List<Subject> subjects;

	public Student() {
		super();
	}

	
	public Student(String name, int marks, Address address, List<Subject> subjects) {
		super();
		this.name = name;
		this.marks = marks;
		this.address = address;
		this.subjects = subjects;
	}


	public Student(int rollno, String name, int marks, Address address, List<Subject> subjects) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.marks = marks;
		this.address = address;
		this.subjects = subjects;
	}


	public int getRollno() {
		return rollno;
	}


	public void setRollno(int rollno) {
		this.rollno = rollno;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getMarks() {
		return marks;
	}


	public void setMarks(int marks) {
		this.marks = marks;
	}


	public Address getAddress() {
		return address;
	}


	public void setAddress(Address address) {
		this.address = address;
	}

	public List<Subject> getSubjects() {
		return subjects;
	}
	
	public void setSubjects(List<Subject> subjects) {
		this.subjects = subjects;
	}
	
	@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", name=" + name + "]";
	}
	
	
	
}
