package com.abhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.entity.Laptops;

public interface LaptopRepo extends JpaRepository<Laptops, Integer> {

}
