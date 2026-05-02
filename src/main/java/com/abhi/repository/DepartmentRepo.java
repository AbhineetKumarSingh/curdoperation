package com.abhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.entity.Department;

public interface DepartmentRepo extends JpaRepository<Department, Integer> {

}
