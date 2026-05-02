package com.abhi.dto;

import java.util.List;

public class StudentDto {
	private Integer id;
	private Integer rollNo;
	private Integer marks;
	private AddressDto address;
	private DepartmentDto dept;
	private List<LaptopsDto> laptop;

	public StudentDto() {

	}

	public StudentDto(Integer id, Integer rollNo, Integer marks, AddressDto address, DepartmentDto dept,
			List<LaptopsDto> laptop) {
		super();
		this.id = id;
		this.rollNo = rollNo;
		this.marks = marks;
		this.address = address;
		this.dept = dept;
		this.laptop = laptop;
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

	public AddressDto getAddress() {
		return address;
	}

	public void setAddress(AddressDto address) {
		this.address = address;
	}

	public DepartmentDto getDept() {
		return dept;
	}

	public void setDept(DepartmentDto dept) {
		this.dept = dept;
	}

	public List<LaptopsDto> getLaptop() {
		return laptop;
	}

	public void setLaptop(List<LaptopsDto> laptop) {
		this.laptop = laptop;
	}

	@Override
	public String toString() {
		return "StudentDto [id=" + id + ", rollNo=" + rollNo + ", marks=" + marks + ", address=" + address + ", dept="
				+ dept + ", laptop=" + laptop + "]";
	}

}
