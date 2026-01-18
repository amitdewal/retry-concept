package com.ecommerce.eurekaa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.eurekaa.service.TestService;

@RestController
public class TestController {

	@Autowired
	private TestService service;

	@GetMapping("/test")
	public ResponseEntity<String> testEndpoint() {
		System.out.println("Test endpoint called");
		String response = service.callCalleeService();
		System.out.println("Response from callee service: " + response);
		return new ResponseEntity<String>(response, HttpStatus.OK);

	}

}
