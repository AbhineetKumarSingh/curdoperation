package com.abhi.dto;



public class StudentAndLaptop {
	
	private Integer id;
	private Integer rollNo;
	private String name;
	
	public StudentAndLaptop() {
		super();
	}

	public StudentAndLaptop(Integer id, Integer rollNo, String name) {
		super();
		this.id = id;
		this.rollNo = rollNo;
		this.name = name;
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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "StudentAndLaptop [id=" + id + ", rollNo=" + rollNo + ", name=" + name + "]";
	}

}
