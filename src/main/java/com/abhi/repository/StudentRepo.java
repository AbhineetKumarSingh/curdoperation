package com.abhi.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.abhi.dto.StudentAndLaptop;
import com.abhi.entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {
	
	//GET ALL STUDENT
	@Query("SELECT S FROM Student S ORDER BY rollNo")    // HQL OR JPQL query
	List<Student> getAllStudents();
	
	@Query(value = "SELECT * FROM Students",nativeQuery = true)   //native sql query
	List<Student> getAllStudentss();
	
	@Query("SELECT S FROM Student S Where id=?1")  //positional parameter
	Student getStudentsById(Integer id);
	
	//@Query("SELECT S FROM Student S Where rollNo=:rollno")  //named parameter
	@Query("SELECT S FROM Student S Where S.rollNo=:rollno")
	Student getStudentsByRollNo(Integer rollno);
	
	@Query("SELECT S.marks FROM Student S")    // single column value return
	List<Integer> getAllStudentMarks();
	
	@Query("SELECT S.marks,S.rollNo FROM Student S")   // all 2 column value return
	List<Object[]> getAllStudentMarksAndRollno();
	
	@Query("SELECT S.marks,S.rollNo FROM Student S where S.id=:id")   // all 2 column value return
	Object getStudentMarksAndRollno(Integer id);

	Optional<Student> findByRollNo(Integer rno);
	
	List<Student> findByAddressCity(String city);
	
	
	
	//JOIN
	
// Approach 1
//	@Query("select s.id,s.rollNo,l.name from Student s Inner Join s.laptop as l")
//	public  List<Object[]> fetchStudentDetailsAndLaptopName(); 
	
// Approach 2	
	@Query("select new com.abhi.dto.StudentAndLaptop( s.id,s.rollNo,l.name) from Student s Inner Join s.laptop as l")
	public  List<StudentAndLaptop> fetchStudentDetailsAndLaptopName(); 
	
	

	
	//boolean existsByRollNo(Integer rno);

}
