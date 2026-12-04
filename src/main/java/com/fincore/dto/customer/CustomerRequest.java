package com.fincore.dto.customer;

import java.time.LocalDate;

import lombok.Data;
@Data
public class CustomerRequest {

	private String firstName;
	private String lastName;
	private String email;
	private String mobileNumber;
	private String address;
	private LocalDate dateOfBirth;
}