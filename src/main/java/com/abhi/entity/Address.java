package com.abhi.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "Addresses")
public class Address {
	
	@Id
	@Column(name = "House-No")
	private Integer id;
	
	private String state;
	private String city;
	
	//@OneToOne(mappedBy = "address")
	// private Student student;
	
	public Address() {
		
	}
	
	public Address(Integer id, String state, String city,Student student) {
		super();
		this.id = id;
		this.state = state;
		this.city = city;
	//	this.student= student;
	}

	public Address(Integer id, String state, String city) {
		super();
		this.id = id;
		this.state = state;
		this.city = city;
		
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	/*
	 * public void setStudent(Student student) { this.student=student; }
	 * 
	 * public Student getStudent() { return student; }
	 */

	@Override
	public String toString() {
		return "Address [id=" + id + ", state=" + state + ", city=" + city +  "]";
	}

}
