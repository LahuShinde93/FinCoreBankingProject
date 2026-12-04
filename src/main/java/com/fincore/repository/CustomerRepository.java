package com.fincore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fincore.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

	
}
