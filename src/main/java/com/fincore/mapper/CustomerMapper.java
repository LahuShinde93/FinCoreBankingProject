package com.fincore.mapper;

import com.fincore.dto.customer.CustomerRequest;
import com.fincore.dto.customer.CustomerResponse;
import com.fincore.entity.Customer;

public class CustomerMapper {

	public static Customer toCustomerEntity(CustomerRequest custReq) {

		if (custReq == null) {
			return null;
		}

		Customer cust = new Customer();

		cust.setAddress(custReq.getAddress());
		cust.setLastName(custReq.getLastName());
		cust.setFirstName(custReq.getFirstName());
		cust.setEmail(custReq.getEmail());
		cust.setMobileNumber(custReq.getMobileNumber());
		cust.setDateOfBirth(custReq.getDateOfBirth());

		return cust;
	}

	public static CustomerResponse toCustomerResponse(Customer customer) {

		if (customer == null) {
			return null;
		}

		CustomerResponse custResp = new CustomerResponse();

		custResp.setAddress(customer.getAddress());
		custResp.setLastName(customer.getLastName());
		custResp.setFirstName(customer.getFirstName());
		custResp.setEmail(customer.getEmail());
		custResp.setMobileNumber(customer.getMobileNumber());
		custResp.setDateOfBirth(customer.getDateOfBirth());
		custResp.setStatus(customer.getStatus());
		custResp.setCreatedAt(customer.getCreatedAt());
		custResp.setUpdatedAt(customer.getUpdatedAt());
		return custResp;
	}
}
