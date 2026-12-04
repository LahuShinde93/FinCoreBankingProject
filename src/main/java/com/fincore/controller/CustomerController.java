package com.fincore.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fincore.dto.customer.CustomerRequest;
import com.fincore.dto.customer.CustomerResponse;
import com.fincore.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

	private CustomerService custService;

	public CustomerController(CustomerService custService) {
		this.custService = custService;
	}

	@PostMapping("/register")
	public ResponseEntity<CustomerResponse> registerCustomers(@RequestBody @Valid CustomerRequest custReq) {

		return ResponseEntity.ok(custService.registerCustomer(custReq));
	}
}
