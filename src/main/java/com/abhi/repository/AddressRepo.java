package com.abhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.entity.Address;

public interface AddressRepo extends JpaRepository<Address, Integer> {

}
