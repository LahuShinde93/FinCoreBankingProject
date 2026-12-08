package com.fincore.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fincore.dto.customer.CustomerRequest;
import com.fincore.dto.customer.CustomerResponse;
import com.fincore.dto.customer.UpdateCustomerName;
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

	@GetMapping("/{customerId}")
	public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long customerId) {

		return ResponseEntity.ok(custService.getCustomerById(customerId));
	}

	@GetMapping("/getAll")
	public ResponseEntity<List<CustomerResponse>> getAllCustomers() {
		return ResponseEntity.ok(custService.getAllCustomers());
	}

	@PutMapping("/update/{customerId}")
	public ResponseEntity<CustomerResponse> updateCustomer(@Valid @PathVariable Long customerId,
			@RequestBody CustomerRequest req) {
		return ResponseEntity.ok(custService.updateCustomer(customerId, req));
	}

	@DeleteMapping("/delete/{customerId}")
	public ResponseEntity<String> deleteUser(@PathVariable Long customerId) {
		return ResponseEntity.ok(custService.deleteCustomerById(customerId));
	}

	@PatchMapping("/update_cust_name/{customerId}")
	public String updateCustName(@PathVariable Long customerId, @RequestBody UpdateCustomerName updateCustName) {
		return custService.updateCustomerName(customerId, updateCustName);
	}
}
