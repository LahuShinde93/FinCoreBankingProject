package com.fincore.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fincore.dto.customer.CustomerRequest;
import com.fincore.dto.customer.CustomerResponse;
import com.fincore.dto.customer.UpdateCustomerName;
import com.fincore.entity.Customer;
import com.fincore.exception.GenericException;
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

	public CustomerResponse getCustomerById(Long customerId) {

		Customer customer = customerRepo.findById(customerId)
				.orElseThrow(() -> new GenericException("Customer not found with ID: " + customerId));

		return CustomerMapper.toCustomerResponse(customer);
	}

	public List<CustomerResponse> getAllCustomers() {
		return customerRepo.findAll().stream().map(CustomerMapper::toCustomerResponse).toList();
	}

	public CustomerResponse updateCustomer(Long customerId, CustomerRequest req) {
		Customer existing = customerRepo.findById(customerId)
				.orElseThrow(() -> new GenericException("Customer not found with ID: " + customerId));

		existing.setAddress(req.getAddress());
		existing.setFirstName(req.getFirstName());
		existing.setLastName(req.getLastName());
		existing.setEmail(req.getEmail());
		existing.setMobileNumber(req.getMobileNumber());
		existing.setDateOfBirth(req.getDateOfBirth());
		customerRepo.save(existing);
		return CustomerMapper.toCustomerResponse(existing);
	}

	public String deleteCustomerById(Long customerId) {

		customerRepo.findById(customerId)
				.orElseThrow(() -> new GenericException("Customer Not found with this Id : " + customerId));
		customerRepo.deleteById(customerId);
		return "Customer Deleted Successfully!";
	}

	public String updateCustomerName(Long customerId, UpdateCustomerName updatecust) {

		
		Customer customer = customerRepo.findById(customerId)
				.orElseThrow(() -> new GenericException());

		customer.setFirstName(updatecust.getFirstName());
		customer.setLastName(updatecust.getLastName());

		customerRepo.save(customer);

		return "customer name updated successfully!";
	}
}
