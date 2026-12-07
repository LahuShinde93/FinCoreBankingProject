package com.fincore.dto.customer;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CustomerResponse {

	private String firstName;
	private String lastName;
	private String email;
	private String mobileNumber;
	private String address;
	private LocalDate dateOfBirth;
	private String status;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

}
