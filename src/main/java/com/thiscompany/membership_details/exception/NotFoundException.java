package com.thiscompany.membership_details.exception;

import lombok.Getter;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Getter
public class NotFoundException extends ApiCoreException {

	public NotFoundException(String message, Object[] args) {
		super(message, NOT_FOUND, args);
	}

}
