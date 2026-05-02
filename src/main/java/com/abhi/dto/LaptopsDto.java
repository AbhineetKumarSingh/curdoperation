package com.abhi.dto;

import lombok.Data;

@Data
public class LaptopsDto {

	private Integer id;
	private String name;

	public LaptopsDto() {

	}

	public LaptopsDto(Integer id, String laptopName) {
		super();
		this.id = id;
		this.name = laptopName;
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

	public void setLaptopName(String laptopName) {
		this.name = laptopName;
	}

	@Override
	public String toString() {
		return "LaptopsDto [id=" + id + ", name=" + name + "]";
	}
	
	

}
