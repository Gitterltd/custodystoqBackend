package com.muchallen.stoq.elements;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.muchallen.stoq.elements.RestResponseReportsObjects;

public class RestResponseReport extends ResponseEntity<RestResponseReportsObjects> {
	public RestResponseReport(RestResponseReportsObjects body, HttpStatus statusCode) {
		super(body, statusCode);
	}
}
