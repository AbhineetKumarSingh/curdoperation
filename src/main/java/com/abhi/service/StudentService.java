package com.abhi.service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhi.dto.StudentAndLaptop;
import com.abhi.dto.StudentDto;
import com.abhi.entity.Address;
import com.abhi.entity.Department;
import com.abhi.entity.Laptops;
import com.abhi.entity.Student;
import com.abhi.exception.DuplicateResourceException;
import com.abhi.exception.ResourceNotFoundException;
import com.abhi.repository.DepartmentRepo;
import com.abhi.repository.LaptopRepo;
import com.abhi.repository.StudentRepo;

@Service
public class StudentService implements IService {

	@Autowired
	private StudentRepo studentRepo;

	@Autowired
	private DepartmentRepo deptRepo;

	@Autowired
	private LaptopRepo laptopRepo;

	@Autowired(required = true)
	private ModelMapper mapper;

	@Override
	public StudentDto saveSudent(StudentDto dto) {
		studentRepo.findByRollNo(dto.getRollNo()).ifPresent(s -> {
			throw new DuplicateResourceException("RollNo already exists");
		});
		Student student = new Student();
		student.setRollNo(dto.getRollNo());
		student.setMarks(dto.getMarks());

		student.setAddress(mapper.map(dto.getAddress(), Address.class));

		Department dept = deptRepo.findById(dto.getDept().getId())
				.orElseThrow(() -> new ResourceNotFoundException("Department not found"));
		student.setDept(dept);

		// Laptop (IMPORTANT FIX)

		List<Laptops> laptops = Optional.ofNullable(dto.getLaptop()).orElse(Collections.emptyList()).stream().map(l -> {
			Laptops lap = new Laptops();

			//lap.setId(l.getId());
			lap.setName(l.getName());
			lap.setStudent(student);
			return lap;
		}).collect(Collectors.toList());

		student.setLaptop(laptops);

		Student saved = studentRepo.save(student);

		return mapper.map(saved, StudentDto.class);

	}
	
	@Override
	public List<StudentDto> getAllStudent() {

		 return studentRepo.findAll()
	                .stream()
	                .map(s -> mapper.map(s, StudentDto.class))
	                .collect(Collectors.toList());
	}

	public List<Integer> getAllStudentsMarks() {
		List<Integer> studentsByMarks = studentRepo.getAllStudentMarks();
		System.out.println(studentsByMarks);
		return studentsByMarks;
	}

	public List<Object[]> getAllStudentsMarksAndRollNo() {
		List<Object[]> studentsByMarks = studentRepo.getAllStudentMarksAndRollno();
		studentsByMarks.stream().map(x -> x[0] + "====== " + x[1]).forEach(System.out::println);
		return studentsByMarks;
	}

	public Object getStudentsMarksAndRollNo(Integer id) {
		Object studentsByMarks[] = (Object[]) studentRepo.getStudentMarksAndRollno(id);
		System.out.println(studentsByMarks[0] + "+++" + studentsByMarks[1]);
		return studentsByMarks;
	}

	public List<Student> getAllCity(String city) {
		List<Student> studentsByCity = studentRepo.findByAddressCity(city);
		System.out.println(studentsByCity);
		return studentsByCity;
	}

	/*
	 * public List<Object[]> getAllStudentAndLaptop(){ List<Object[]>
	 * studentsandlaptop = studentRepo.fetchStudentDetailsAndLaptopName();
	 * 
	 * for(Object[] o: studentsandlaptop) { System.out.println(o[0] + " "+ o[1] +
	 * " "+o[2]); } return studentsandlaptop; }
	 */

	public List<StudentAndLaptop> getAllStudentAndLaptop() {
		List<StudentAndLaptop> studentsandlaptop = studentRepo.fetchStudentDetailsAndLaptopName();

		for (StudentAndLaptop o : studentsandlaptop) {
			System.out.println(o);
		}
		return studentsandlaptop;
	}

	@Override
	public StudentDto updateStudent(StudentDto s, Integer id) {

		return null;
	}

	@Override
	public StudentDto getStudentById(Integer id) {
		Optional<Student> findById = studentRepo.findById(id);
		StudentDto map = null;
		if (findById.isPresent()) {
			Student student = findById.get();
			mapper.map(student, StudentDto.class);
		}

		return map;
	}

	@Override
	public StudentDto getStudentByRollNo(Integer rno) {

		return null;
	}

	

	@Override
	public void deleteAllStudent() {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteStudentById(Integer id) {
		// TODO Auto-generated method stub

	}

	@Override
	public StudentDto patch(Integer id, StudentDto dto) {
		// TODO Auto-generated method stub
		return null;
	}

}
