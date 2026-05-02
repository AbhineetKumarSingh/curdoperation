package com.abhi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abhi.dto.StudentAndLaptop;
import com.abhi.dto.StudentDto;
import com.abhi.entity.Student;
import com.abhi.service.IService;
import com.abhi.service.StudentService;

@RestController
@RequestMapping("/std")
public class StudentController {

	@Autowired
	public IService service;

	@Autowired
	public StudentService services;

	@PostMapping("/save")
	public ResponseEntity<String> uploadStudentDetails(@RequestBody StudentDto stud) {
		service.saveSudent(stud);
		return new ResponseEntity<String>("student upload sucessfully", HttpStatus.CREATED);
	}


	@GetMapping()
	public ResponseEntity<List<StudentDto>> getStudentDetails() {
		List<StudentDto> allStudent = service.getAllStudent();
		return new ResponseEntity<List<StudentDto>>(allStudent, HttpStatus.ACCEPTED);
	}

	@GetMapping("/{id}")
	public ResponseEntity<StudentDto> getStudentDetailsById(@PathVariable("id") Integer id) {
		StudentDto studentById = service.getStudentById(id);
		return new ResponseEntity<StudentDto>(studentById, HttpStatus.ACCEPTED);
	}

	/*
	 * @GetMapping("rn/{rollno}") public ResponseEntity<Student>
	 * getStudentDetailsByRollNo(@PathVariable("rollno") Integer rollNo) { Student
	 * allStudent = service.getStudentByRollNo(rollNo); return new
	 * ResponseEntity<Student>(allStudent, HttpStatus.ACCEPTED); }
	 */
	
	/*
	 * @PutMapping("/{id}") public ResponseEntity<String>
	 * updateStudentDetails(@RequestBody Student stud, @PathVariable Integer id) {
	 * service.updateStudent(stud, id); return new
	 * ResponseEntity<String>("student data updated sucessfully",
	 * HttpStatus.CREATED); }
	 */

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteStudentDetailsById(@PathVariable Integer id) {
		service.deleteStudentById(id);
		return new ResponseEntity<String>("Delete " + id + " Successfully", HttpStatus.OK);
	}

	@DeleteMapping()
	public ResponseEntity<String> deleteAllStudentDetails() {
		service.deleteAllStudent();
		return new ResponseEntity<String>("Delete All Student Successfully", HttpStatus.OK);
	}

	//

//	@GetMapping()
//	public ResponseEntity<List<Student>> getAllStudentDetails() {
//		List<Student> allStudent = services.getAllStudents();
//		return new ResponseEntity<List<Student>>(allStudent, HttpStatus.ACCEPTED);
//	}

//	@GetMapping("id/{ids}")
//	public ResponseEntity<Student> getStudentById(@PathVariable("ids") Integer id) {
//		Student allStudent = services.getStudentsById(id);
//		return new ResponseEntity<Student>(allStudent, HttpStatus.ACCEPTED);
//	}

//	@GetMapping("rollno/{rollno}")
//	public ResponseEntity<Student> getStudentByRollno(@PathVariable("rollno") Integer rollNo) {
//		Student allStudent = services.getStudentsByRollNo(rollNo);
//		return new ResponseEntity<Student>(allStudent, HttpStatus.ACCEPTED);
//	}

	@GetMapping("/marks")
	public ResponseEntity<List<Integer>> getStudentByMarks() {
		List<Integer> allStudent = services.getAllStudentsMarks();
		return new ResponseEntity<List<Integer>>(allStudent, HttpStatus.ACCEPTED);
	}

	@GetMapping("/marks/rollno")
	public ResponseEntity<List<Object[]>> getStudentByMarksAndRollno() {
		List<Object[]> allStudent = services.getAllStudentsMarksAndRollNo();
		return new ResponseEntity<List<Object[]>>(allStudent, HttpStatus.ACCEPTED);
	}

	@GetMapping("/marks/rollno/{id}")
	public ResponseEntity<Object> getStudentByMarksAndRollno(@PathVariable Integer id) {
		Object allStudent = services.getStudentsMarksAndRollNo(id);
		return new ResponseEntity<Object>(allStudent, HttpStatus.ACCEPTED);
	}

	@GetMapping("/city/{city}")
	public ResponseEntity<List<Student>> getStudentByCity(@PathVariable String city) {
		List<Student> allStudentCity = services.getAllCity(city);
		return new ResponseEntity<List<Student>>(allStudentCity, HttpStatus.ACCEPTED);
	}

//	@GetMapping("/laptop")
//	public ResponseEntity<List<Object[]>> getStudentAndLaptop() {
//		List<Object[]> allStudentandlaptop = services.getAllStudentAndLaptop();
//		return new ResponseEntity<List<Object[]>>(allStudentandlaptop, HttpStatus.ACCEPTED);
//	}

//	@GetMapping("/laptop")
//	public ResponseEntity<List<StudentAndLaptop>> getStudentAndLaptop() {
//		List<StudentAndLaptop> allStudentandlaptop = services.getAllStudentAndLaptop();
//		return new ResponseEntity<List<StudentAndLaptop>>(allStudentandlaptop, HttpStatus.ACCEPTED);
//	}

}
