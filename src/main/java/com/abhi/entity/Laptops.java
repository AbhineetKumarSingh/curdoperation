package com.abhi.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Laptops {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	@ManyToOne
	@JoinColumn(name = "FK-Student-id")
	private Student student;

	public Laptops() {

	}

	public Laptops(Integer id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	public Laptops(Integer id, String name,Student student) {
		super();
		this.id = id;
		this.name = name;
		this.student=student;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	@Override
	public String toString() {
		return "Laptops [id=" + id + ", name=" + name + ", student=" + student + "]";
	}
	
	
	
	

}
