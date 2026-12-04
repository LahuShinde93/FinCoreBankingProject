package com.fincore.service;

import org.springframework.stereotype.Service;

import com.fincore.dto.customer.CustomerRequest;
import com.fincore.dto.customer.CustomerResponse;
import com.fincore.entity.Customer;
import com.fincore.mapper.CustomerMapper;
import com.fincore.repository.CustomerRepository;

@Service
public class CustomerService {

	private CustomerRepository customerRepo;

	public CustomerService(CustomerRepository customerRepo) {
		this.customerRepo = customerRepo;
	}

	public CustomerResponse registerCustomer(CustomerRequest custReq) {

		Customer customerEntity = CustomerMapper.toCustomerEntity(custReq);

		Customer save = customerRepo.save(customerEntity);

		return CustomerMapper.toCustomerResponse(save);

	}
}
