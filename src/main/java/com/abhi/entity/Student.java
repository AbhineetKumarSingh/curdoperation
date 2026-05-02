package com.abhi.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Students")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Column(unique = true)
	private Integer rollNo;
	private Integer marks;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "FK-Address-id", unique = true)
	private Address address;

	@ManyToOne()
	@JoinColumn(name = "FK-Dept-id")
	private Department dept;

	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
	// @JoinColumn(name = "FK-Student-id", referencedColumnName = "id")
	private List<Laptops> laptop;

	public Student() {

	}

	public Student(List<Laptops> laptop, Department dept, Address address, Integer id, Integer rollNo, Integer marks) {
		super();
		this.laptop = laptop;
		this.dept = dept;
		this.address = address;
		this.id = id;
		this.rollNo = rollNo;
		this.marks = marks;
	}

	public Student(Integer id, Integer rollNo, Integer marks) {
		super();

		this.id = id;
		this.rollNo = rollNo;
		this.marks = marks;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getRollNo() {
		return rollNo;
	}

	public void setRollNo(Integer rollNo) {
		this.rollNo = rollNo;
	}

	public Integer getMarks() {
		return marks;
	}

	public void setMarks(Integer marks) {
		this.marks = marks;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public Department getDept() {
		return dept;
	}

	public void setDept(Department dept) {
		this.dept = dept;
	}

	public List<Laptops> getLaptop() {
		return laptop;
	}

	public void setLaptop(List<Laptops> laptop) {
		this.laptop = laptop;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", rollNo=" + rollNo + ", marks=" + marks + ", address=" + address + ", dept="
				+ dept + ", laptop=" + laptop + "]";
	}

}
