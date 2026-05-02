package com.abhi.dto;

public class AddressDto {

	private Integer id;

	private String state;
	private String city;

	public AddressDto() {

	}

	public AddressDto(Integer id, String state, String city) {
		super();
		this.id = id;
		this.state = state;
		this.city = city;
		// this.student= student;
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
		return "Address [id=" + id + ", state=" + state + ", city=" + city + "]";
	}

}
