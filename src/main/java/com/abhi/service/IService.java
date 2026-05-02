package com.abhi.service;

import java.util.List;

import com.abhi.dto.StudentDto;

public interface IService {

	StudentDto saveSudent(StudentDto s);

	StudentDto updateStudent(StudentDto s, Integer id);
	
	StudentDto patch(Integer id, StudentDto dto);

	List<StudentDto> getAllStudent();

	StudentDto getStudentById(Integer id);

	StudentDto getStudentByRollNo(Integer rno);

	void deleteAllStudent();

	void deleteStudentById(Integer id);

}
