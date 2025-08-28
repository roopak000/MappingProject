package com.tka.july21;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="address", schema="ipl2025db")
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)	
	private int aid;
	private String city;
	private String mob;
	
	@OneToOne(mappedBy = "address")
	private Student student;
	
	public Address() {
		super();
	}
	
	public Address(String city, String mob) {
		super();
		this.city = city;
		this.mob = mob;
	}
	
	public Address(int aid, String city, String mob) {
		super();
		this.aid = aid;
		this.city = city;
		this.mob = mob;
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getMob() {
		return mob;
	}

	public void setMob(String mob) {
		this.mob = mob;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}
	
	
}
