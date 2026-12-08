package com.fincore.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;



@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class ExceptionErrorResponse {

	private int statusCode;
	private String status;
	private String message;
	private LocalDateTime timeStamp;
}
